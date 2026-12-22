package ma.gmao.dto.utilisateur;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UtilisateurEtatDTO {

    @NotNull(message = "L'état actif/inactif est obligatoire")
    private Boolean actif;

    @NotNull(
            message = "La version est obligatoire pour le contrôle de concurrence"
    )
    @PositiveOrZero(
            message = "La version doit être positive ou égale à zéro"
    )
    private Long version;
}