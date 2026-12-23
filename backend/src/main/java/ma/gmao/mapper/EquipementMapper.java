package ma.gmao.mapper;

import ma.gmao.dto.equipement.EquipementRequestDTO;
import ma.gmao.dto.equipement.EquipementResponseDTO;
import ma.gmao.dto.equipement.EquipementUpdateDTO;
import ma.gmao.entity.Equipement;
import org.springframework.stereotype.Component;

@Component
public class EquipementMapper {

    public Equipement toEntity(
            EquipementRequestDTO dto
    ) {

        Equipement equipement = new Equipement();

        equipement.setReference(dto.getReference().strip());
        equipement.setNom(dto.getNom().strip());
        equipement.setDescription(dto.getDescription());

        return equipement;
    }

    public EquipementResponseDTO toResponseDTO(
            Equipement equipement
    ) {

        EquipementResponseDTO dto =
                new EquipementResponseDTO();

        dto.setId(equipement.getId());

        dto.setReference(equipement.getReference());

        dto.setNom(equipement.getNom());

        dto.setDescription(equipement.getDescription());

        dto.setEtat(equipement.getEtat());

        dto.setAtelierId(
                equipement.getAtelier().getId()
        );

        dto.setAtelierNom(
                equipement.getAtelier().getNom()
        );

        dto.setSiteId(
                equipement.getAtelier()
                        .getSite()
                        .getId()
        );

        dto.setSiteNom(
                equipement.getAtelier()
                        .getSite()
                        .getNom()
        );

        dto.setTypeMachineId(
                equipement.getTypeMachine().getId()
        );

        dto.setTypeMachineLibelle(
                equipement.getTypeMachine().getLibelle()
        );

        dto.setClientUuid(equipement.getClientUuid());

        dto.setVersion(equipement.getVersion());

        dto.setCreatedAt(equipement.getCreatedAt());

        dto.setUpdatedAt(equipement.getUpdatedAt());

        return dto;
    }

    public void updateEntity(
            Equipement equipement,
            EquipementUpdateDTO dto
    ) {

        equipement.setReference(dto.getReference().strip());

        equipement.setNom(dto.getNom().strip());

        equipement.setDescription(dto.getDescription());
    }
}