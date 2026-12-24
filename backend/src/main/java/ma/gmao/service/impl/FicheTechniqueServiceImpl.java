package ma.gmao.service.impl;

import lombok.RequiredArgsConstructor;
import ma.gmao.dto.fichetechnique.FicheTechniqueRequestDTO;
import ma.gmao.dto.fichetechnique.FicheTechniqueResponseDTO;
import ma.gmao.dto.fichetechnique.FicheTechniqueUpdateDTO;
import ma.gmao.entity.Equipement;
import ma.gmao.entity.FicheTechnique;
import ma.gmao.exception.ConflictException;
import ma.gmao.exception.ResourceNotFoundException;
import ma.gmao.mapper.FicheTechniqueMapper;
import ma.gmao.repository.EquipementRepository;
import ma.gmao.repository.FicheTechniqueRepository;
import ma.gmao.service.FicheTechniqueService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class FicheTechniqueServiceImpl
        implements FicheTechniqueService {

    private final FicheTechniqueRepository ficheTechniqueRepository;

    private final EquipementRepository equipementRepository;

    private final FicheTechniqueMapper ficheTechniqueMapper;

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

    private FicheTechnique trouverFicheOuThrow(
            Long equipementId
    ) {

        return ficheTechniqueRepository
                .findByEquipement_Id(equipementId)
                .orElseThrow(() -> {

                    if (!equipementRepository
                            .existsById(equipementId)) {

                        return new ResourceNotFoundException(
                                "Équipement introuvable avec l'identifiant : "
                                        + equipementId
                        );
                    }

                    return new ResourceNotFoundException(
                            "Aucune fiche technique pour l'équipement : "
                                    + equipementId
                    );
                });
    }

    private void verifierVersion(
            Long versionRecue,
            Long versionCourante
    ) {

        if (versionRecue == null ||
                !versionRecue.equals(versionCourante)) {

            throw new ConflictException(
                    "Cette fiche technique a été modifiée par un autre utilisateur. "
                            + "Veuillez actualiser les données."
            );
        }
    }

    @Override
    @Transactional
    public FicheTechniqueResponseDTO creer(
            Long equipementId,
            FicheTechniqueRequestDTO dto
    ) {

        Equipement equipement =
                trouverEquipementOuThrow(equipementId);

        if (ficheTechniqueRepository
                .existsByEquipement_Id(equipementId)) {

            throw new ConflictException(
                    "Cet équipement possède déjà une fiche technique."
            );
        }

        FicheTechnique fiche =
                ficheTechniqueMapper.toEntity(dto);

        fiche.setEquipement(equipement);

        FicheTechnique ficheEnregistree =
                ficheTechniqueRepository.saveAndFlush(fiche);

        return ficheTechniqueMapper.toResponseDTO(
                ficheEnregistree
        );
    }

    @Override
    @Transactional(readOnly = true)
    public FicheTechniqueResponseDTO consulterParEquipement(
            Long equipementId
    ) {

        FicheTechnique fiche =
                trouverFicheOuThrow(equipementId);

        return ficheTechniqueMapper.toResponseDTO(fiche);
    }

    @Override
    @Transactional
    public FicheTechniqueResponseDTO modifier(
            Long equipementId,
            FicheTechniqueUpdateDTO dto
    ) {

        FicheTechnique fiche =
                trouverFicheOuThrow(equipementId);

        verifierVersion(
                dto.getVersion(),
                fiche.getVersion()
        );

        ficheTechniqueMapper.updateEntity(fiche, dto);

        FicheTechnique ficheModifiee =
                ficheTechniqueRepository.saveAndFlush(fiche);

        return ficheTechniqueMapper.toResponseDTO(
                ficheModifiee
        );
    }
}