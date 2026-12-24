package ma.gmao.dto.equipement;

import lombok.Getter;
import lombok.Setter;
import ma.gmao.enums.EtatEquipement;

import java.time.LocalDateTime;

@Getter
@Setter
public class HistoriqueEtatResponseDTO {

    private Long id;

    private Long equipementId;

    private EtatEquipement ancienEtat;

    private EtatEquipement nouvelEtat;

    private LocalDateTime dateChangement;

    private String commentaire;

    private Long versionEquipement;
}