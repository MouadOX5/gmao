package ma.gmao.mapper;

import ma.gmao.dto.atelier.AtelierRequestDTO;
import ma.gmao.dto.atelier.AtelierResponseDTO;
import ma.gmao.dto.atelier.AtelierUpdateDTO;
import ma.gmao.entity.Atelier;
import org.springframework.stereotype.Component;

@Component
public class AtelierMapper {

    public Atelier toEntity(AtelierRequestDTO dto) {

        Atelier atelier = new Atelier();

        atelier.setNom(dto.getNom().strip());

        atelier.setDescription(
                dto.getDescription() == null
                        ? null
                        : dto.getDescription().strip()
        );

        return atelier;
    }

    public AtelierResponseDTO toResponseDTO(Atelier atelier) {

        AtelierResponseDTO dto = new AtelierResponseDTO();

        dto.setId(atelier.getId());
        dto.setNom(atelier.getNom());
        dto.setDescription(atelier.getDescription());
        dto.setActif(atelier.getActif());

        dto.setSiteId(atelier.getSite().getId());
        dto.setSiteNom(atelier.getSite().getNom());

        dto.setClientUuid(atelier.getClientUuid());
        dto.setVersion(atelier.getVersion());
        dto.setCreatedAt(atelier.getCreatedAt());
        dto.setUpdatedAt(atelier.getUpdatedAt());

        return dto;
    }

    public void updateEntity(
            Atelier atelier,
            AtelierUpdateDTO dto
    ) {

        atelier.setNom(dto.getNom().strip());

        atelier.setDescription(
                dto.getDescription() == null
                        ? null
                        : dto.getDescription().strip()
        );
    }
}