package ma.gmao.dto.equipement;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EquipementRequestDTO {

    @NotBlank(
            message = "La référence de l'équipement est obligatoire"
    )
    @Size(
            max = 100,
            message = "La référence ne doit pas dépasser 100 caractères"
    )
    private String reference;

    @NotBlank(
            message = "Le nom de l'équipement est obligatoire"
    )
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

    @NotNull(
            message = "L'atelier est obligatoire"
    )
    @Positive(
            message = "L'identifiant de l'atelier doit être positif"
    )
    private Long atelierId;

    @NotNull(
            message = "Le type de machine est obligatoire"
    )
    @Positive(
            message = "L'identifiant du type de machine doit être positif"
    )
    private Long typeMachineId;

    @Null(
            message = "L'état initial est défini automatiquement à EN_SERVICE"
    )
    private String etat;
}