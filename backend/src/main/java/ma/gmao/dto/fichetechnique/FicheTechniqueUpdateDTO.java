package ma.gmao.dto.fichetechnique;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.URL;

import java.time.LocalDate;

@Getter
@Setter
public class FicheTechniqueUpdateDTO {

    @NotBlank(
            message = "Le fabricant est obligatoire"
    )
    @Size(
            max = 255,
            message = "Le fabricant ne doit pas dépasser 255 caractères"
    )
    private String fabricant;

    @NotBlank(
            message = "Le modèle est obligatoire"
    )
    @Size(
            max = 255,
            message = "Le modèle ne doit pas dépasser 255 caractères"
    )
    private String modele;

    @Size(
            max = 150,
            message = "Le numéro de série ne doit pas dépasser 150 caractères"
    )
    private String numeroSerie;

    private LocalDate dateMiseEnService;

    @Size(
            max = 5000,
            message = "Les spécifications techniques ne doivent pas dépasser 5000 caractères"
    )
    private String specificationsTechniques;

    @Size(
            max = 2048,
            message = "Le lien du document ne doit pas dépasser 2048 caractères"
    )
    @URL(
            message = "Le lien du document doit être une URL valide"
    )
    @Pattern(
            regexp = "(?i)^https?://[^\\s/]+(?:/[^\\s]*)?$",
            message = "Le lien doit commencer par http:// ou https:// et contenir un hôte"
    )
    private String lienDocument;

    @NotNull(
            message = "La version est obligatoire"
    )
    @PositiveOrZero(
            message = "La version doit être positive ou nulle"
    )
    private Long version;
}