package ma.gmao.service.impl;

import lombok.RequiredArgsConstructor;
import ma.gmao.dto.equipement.EquipementResponseDTO;
import ma.gmao.dto.equipement.HistoriqueEtatResponseDTO;
import ma.gmao.entity.Equipement;
import ma.gmao.entity.HistoriqueEtat;
import ma.gmao.enums.EtatEquipement;
import ma.gmao.exception.ConflictException;
import ma.gmao.exception.ResourceNotFoundException;
import ma.gmao.mapper.EquipementMapper;
import ma.gmao.mapper.HistoriqueEtatMapper;
import ma.gmao.repository.EquipementRepository;
import ma.gmao.repository.HistoriqueEtatRepository;
import ma.gmao.service.EtatEquipementService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EtatEquipementServiceImpl
        implements EtatEquipementService {

    private final EquipementRepository equipementRepository;

    private final HistoriqueEtatRepository historiqueEtatRepository;

    private final EquipementMapper equipementMapper;

    private final HistoriqueEtatMapper historiqueEtatMapper;

    private Equipement trouverEquipementOuThrow(
            Long equipementId
    ) {

        return equipementRepository.findById(equipementId)
                .orElseThrow(
                        () -> new ResourceNotFoundException(
                                "Équipement introuvable avec l'identifiant : "
                                        + equipementId
                        )
                );
    }

    private void verifierVersion(
            Long versionRecue,
            Long versionCourante
    ) {

        if (versionRecue == null ||
                !versionRecue.equals(versionCourante)) {

            throw new ConflictException(
                    "Cet équipement a été modifié par un autre utilisateur. "
                            + "Veuillez actualiser les données."
            );
        }
    }

    private void verifierTransition(
            EtatEquipement ancienEtat,
            EtatEquipement nouvelEtat
    ) {

        if (nouvelEtat == null) {

            throw new IllegalArgumentException(
                    "Le nouvel état est obligatoire"
            );
        }

        if (ancienEtat == nouvelEtat) {

            throw new ConflictException(
                    "L'équipement est déjà dans l'état "
                            + nouvelEtat
                            + "."
            );
        }
    }

    private String normaliserCommentaire(
            String commentaire
    ) {

        if (commentaire == null || commentaire.isBlank()) {

            return null;
        }

        return commentaire.strip();
    }

    @Override
    @Transactional
    public EquipementResponseDTO changerEtat(
            Long equipementId,
            EtatEquipement nouvelEtat,
            String commentaire,
            Long version
    ) {

        Equipement equipement =
                trouverEquipementOuThrow(equipementId);

        verifierVersion(
                version,
                equipement.getVersion()
        );

        EtatEquipement ancienEtat =
                equipement.getEtat();

        verifierTransition(
                ancienEtat,
                nouvelEtat
        );

        equipement.changerEtat(nouvelEtat);

        Equipement equipementModifie =
                equipementRepository.saveAndFlush(equipement);

        HistoriqueEtat historiqueEtat =
                new HistoriqueEtat(
                        equipementModifie,
                        ancienEtat,
                        normaliserCommentaire(commentaire)
                );

        historiqueEtatRepository.save(historiqueEtat);

        return equipementMapper.toResponseDTO(
                equipementModifie
        );
    }

    @Override
    @Transactional(readOnly = true)
    public List<HistoriqueEtatResponseDTO> consulterHistorique(
            Long equipementId
    ) {

        if (!equipementRepository.existsById(equipementId)) {

            throw new ResourceNotFoundException(
                    "Équipement introuvable avec l'identifiant : "
                            + equipementId
            );
        }

        return historiqueEtatRepository
                .findByEquipement_IdOrderByVersionEquipementDesc(
                        equipementId
                )
                .stream()
                .map(historiqueEtatMapper::toResponseDTO)
                .toList();
    }
}