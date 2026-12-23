package ma.gmao.dto.typemachine;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TypeMachineUpdateDTO {

    @NotBlank(
            message = "Le libellé du type de machine est obligatoire"
    )
    @Size(
            max = 255,
            message = "Le libellé ne doit pas dépasser 255 caractères"
    )
    private String libelle;

    @Size(
            max = 1000,
            message = "La description ne doit pas dépasser 1000 caractères"
    )
    private String description;

    @NotBlank(
            message = "Les caractéristiques sont obligatoires"
    )
    @Size(
            max = 2000,
            message = "Les caractéristiques ne doivent pas dépasser 2000 caractères"
    )
    private String caracteristiques;

    @NotNull(message = "La version est obligatoire")
    @PositiveOrZero(
            message = "La version doit être positive ou nulle"
    )
    private Long version;
}