package ma.gmao.dto.equipement;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import ma.gmao.enums.EtatEquipement;

@Getter
@Setter
public class EquipementEtatDTO {

    @NotNull(
            message = "Le nouvel état est obligatoire"
    )
    private EtatEquipement nouvelEtat;

    @Size(
            max = 1000,
            message = "Le commentaire ne doit pas dépasser 1000 caractères"
    )
    private String commentaire;

    @NotNull(
            message = "La version est obligatoire"
    )
    @PositiveOrZero(
            message = "La version doit être positive ou nulle"
    )
    private Long version;
}