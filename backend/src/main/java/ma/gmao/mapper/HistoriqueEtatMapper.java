package ma.gmao.mapper;

import ma.gmao.dto.equipement.HistoriqueEtatResponseDTO;
import ma.gmao.entity.HistoriqueEtat;
import org.springframework.stereotype.Component;

@Component
public class HistoriqueEtatMapper {

    public HistoriqueEtatResponseDTO toResponseDTO(
            HistoriqueEtat historiqueEtat
    ) {

        HistoriqueEtatResponseDTO dto =
                new HistoriqueEtatResponseDTO();

        dto.setId(
                historiqueEtat.getId()
        );

        dto.setEquipementId(
                historiqueEtat.getEquipement().getId()
        );

        dto.setAncienEtat(
                historiqueEtat.getAncienEtat()
        );

        dto.setNouvelEtat(
                historiqueEtat.getNouvelEtat()
        );

        dto.setDateChangement(
                historiqueEtat.getDateChangement()
        );

        dto.setCommentaire(
                historiqueEtat.getCommentaire()
        );

        dto.setVersionEquipement(
                historiqueEtat.getVersionEquipement()
        );

        return dto;
    }
}