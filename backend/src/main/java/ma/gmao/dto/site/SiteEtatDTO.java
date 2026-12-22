package ma.gmao.dto.site;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SiteEtatDTO {

    @NotNull(message = "L'état du site est obligatoire")
    private Boolean actif;

    @NotNull(message = "La version est obligatoire")
    @PositiveOrZero(
            message = "La version doit être positive ou égale à zéro"
    )
    private Long version;
}