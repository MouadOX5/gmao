package ma.gmao.service.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.LockModeType;
import lombok.RequiredArgsConstructor;
import ma.gmao.dto.equipement.EquipementRequestDTO;
import ma.gmao.dto.equipement.EquipementResponseDTO;
import ma.gmao.dto.equipement.EquipementUpdateDTO;
import ma.gmao.entity.Atelier;
import ma.gmao.entity.Equipement;
import ma.gmao.entity.TypeMachine;
import ma.gmao.exception.ConflictException;
import ma.gmao.exception.ResourceNotFoundException;
import ma.gmao.mapper.EquipementMapper;
import ma.gmao.repository.EquipementRepository;
import ma.gmao.repository.TypeMachineRepository;
import ma.gmao.service.EquipementService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EquipementServiceImpl
        implements EquipementService {

    private final EquipementRepository equipementRepository;

    private final TypeMachineRepository typeMachineRepository;

    private final EquipementMapper equipementMapper;

    private final EntityManager entityManager;

    private Equipement trouverOuThrow(Long id) {

        return equipementRepository.findById(id)
                .orElseThrow(
                        () -> new ResourceNotFoundException(
                                "Équipement introuvable avec l'identifiant : "
                                        + id
                        )
                );
    }

    private Atelier trouverAtelierActif(Long atelierId) {

        Atelier atelier = entityManager.find(
                Atelier.class,
                atelierId,
                LockModeType.PESSIMISTIC_WRITE
        );

        if (atelier == null) {

            throw new ResourceNotFoundException(
                    "Atelier introuvable avec l'identifiant : "
                            + atelierId
            );
        }

        if (!Boolean.TRUE.equals(atelier.getActif())) {

            throw new ConflictException(
                    "L'atelier sélectionné est désactivé."
            );
        }

        return atelier;
    }

    private TypeMachine trouverTypeMachineOuThrow(
            Long typeMachineId
    ) {

        return typeMachineRepository.findById(typeMachineId)
                .orElseThrow(
                        () -> new ResourceNotFoundException(
                                "Type de machine introuvable avec l'identifiant : "
                                        + typeMachineId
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

    private void verifierUniciteCreation(
            String reference
    ) {

        if (equipementRepository
                .existsByReferenceNormalisee(reference)) {

            throw new ConflictException(
                    "Un équipement avec cette référence existe déjà."
            );
        }
    }

    private void verifierUniciteModification(
            String reference,
            Long id
    ) {

        if (equipementRepository
                .existsByReferenceNormaliseeAndIdNot(
                        reference,
                        id
                )) {

            throw new ConflictException(
                    "Un autre équipement avec cette référence existe déjà."
            );
        }
    }

    @Override
    @Transactional
    public EquipementResponseDTO creer(
            EquipementRequestDTO dto
    ) {

        String reference = dto.getReference().strip();

        verifierUniciteCreation(reference);

        Atelier atelier = trouverAtelierActif(
                dto.getAtelierId()
        );

        TypeMachine typeMachine = trouverTypeMachineOuThrow(
                dto.getTypeMachineId()
        );

        Equipement equipement =
                equipementMapper.toEntity(dto);

        equipement.setAtelier(atelier);

        equipement.setTypeMachine(typeMachine);

        Equipement equipementEnregistre =
                equipementRepository.saveAndFlush(equipement);

        return equipementMapper.toResponseDTO(
                equipementEnregistre
        );
    }

    @Override
    @Transactional(readOnly = true)
    public List<EquipementResponseDTO> consulterTous() {

        return equipementRepository
                .findAllByOrderByNomAsc()
                .stream()
                .map(equipementMapper::toResponseDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public EquipementResponseDTO consulterParId(Long id) {

        Equipement equipement = trouverOuThrow(id);

        return equipementMapper.toResponseDTO(equipement);
    }

    @Override
    @Transactional
    public EquipementResponseDTO modifier(
            Long id,
            EquipementUpdateDTO dto
    ) {

        Equipement equipement = trouverOuThrow(id);

        verifierVersion(
                dto.getVersion(),
                equipement.getVersion()
        );

        String reference = dto.getReference().strip();

        verifierUniciteModification(reference, id);

        if (!equipement.getAtelier()
                .getId()
                .equals(dto.getAtelierId())) {

            Atelier nouvelAtelier = trouverAtelierActif(
                    dto.getAtelierId()
            );

            equipement.setAtelier(nouvelAtelier);
        }

        if (!equipement.getTypeMachine()
                .getId()
                .equals(dto.getTypeMachineId())) {

            TypeMachine nouveauTypeMachine =
                    trouverTypeMachineOuThrow(
                            dto.getTypeMachineId()
                    );

            equipement.setTypeMachine(nouveauTypeMachine);
        }

        equipementMapper.updateEntity(equipement, dto);

        Equipement equipementModifie =
                equipementRepository.saveAndFlush(equipement);

        return equipementMapper.toResponseDTO(
                equipementModifie
        );
    }
}