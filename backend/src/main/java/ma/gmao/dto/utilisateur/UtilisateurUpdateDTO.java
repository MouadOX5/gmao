package ma.gmao.dto.utilisateur;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import ma.gmao.enums.Role;

@Getter
@Setter
public class UtilisateurUpdateDTO {

    @NotBlank(message = "Le nom est obligatoire")
    @Size(
            max = 255,
            message = "Le nom ne doit pas dépasser 255 caractères"
    )
    private String nom;

    @NotBlank(message = "Le prénom est obligatoire")
    @Size(
            max = 255,
            message = "Le prénom ne doit pas dépasser 255 caractères"
    )
    private String prenom;

    @NotBlank(message = "L'email est obligatoire")
    @Email(message = "L'email doit être valide")
    @Size(
            max = 255,
            message = "L'email ne doit pas dépasser 255 caractères"
    )
    private String email;

    @NotNull(message = "Le rôle est obligatoire")
    private Role role;

    @NotNull(
            message = "La version est obligatoire pour le contrôle de concurrence"
    )
    @PositiveOrZero(
            message = "La version doit être positive ou égale à zéro"
    )
    private Long version;
}