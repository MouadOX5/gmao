package ma.gmao.dto.fichetechnique;

import lombok.Getter;
import lombok.Setter;
import ma.gmao.enums.EtatEquipement;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
public class FicheTechniqueResponseDTO {

    private Long id;

    private Long equipementId;

    private String equipementReference;

    private String equipementNom;

    private EtatEquipement equipementEtat;

    private String fabricant;

    private String modele;

    private String numeroSerie;

    private LocalDate dateMiseEnService;

    private String specificationsTechniques;

    private String lienDocument;

    private Long version;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}