package ma.gmao.dto.site;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SiteUpdateDTO {

    @NotBlank(message = "Le nom du site est obligatoire")
    @Size(
            max = 255,
            message = "Le nom ne doit pas dépasser 255 caractères"
    )
    private String nom;

    @NotBlank(message = "L'adresse du site est obligatoire")
    @Size(
            max = 255,
            message = "L'adresse ne doit pas dépasser 255 caractères"
    )
    private String adresse;

    @NotNull(message = "La version est obligatoire")
    @PositiveOrZero(
            message = "La version doit être positive ou égale à zéro"
    )
    private Long version;
}