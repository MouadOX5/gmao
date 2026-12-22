package ma.gmao.dto.utilisateur;

import lombok.Getter;
import lombok.Setter;
import ma.gmao.enums.Role;


import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
public class UtilisateurResponseDTO {

    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private Role role;
    private Boolean actif;
    private UUID clientUuid;
    private Long version;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    // AUCUN champ motDePasse : jamais exposé en sortie
}