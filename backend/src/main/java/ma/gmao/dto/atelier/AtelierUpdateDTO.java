package ma.gmao.dto.atelier;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AtelierUpdateDTO {

    @NotBlank(message = "Le nom de l'atelier est obligatoire")
    @Size(
            max = 255,
            message = "Le nom ne doit pas dépasser 255 caractères"
    )
    private String nom;

    @Size(
            max = 1000,
            message = "La description ne doit pas dépasser 1000 caractères"
    )
    private String description;

    @NotNull(message = "Le site est obligatoire")
    @Positive(message = "L'identifiant du site doit être positif")
    private Long siteId;

    @NotNull(message = "La version est obligatoire")
    @PositiveOrZero(
            message = "La version doit être positive ou égale à zéro"
    )
    private Long version;
}