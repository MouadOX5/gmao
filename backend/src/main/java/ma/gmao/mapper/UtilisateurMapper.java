package ma.gmao.mapper;

import ma.gmao.dto.utilisateur.UtilisateurRequestDTO;
import ma.gmao.dto.utilisateur.UtilisateurResponseDTO;
import ma.gmao.dto.utilisateur.UtilisateurUpdateDTO;
import ma.gmao.entity.Utilisateur;
import org.springframework.stereotype.Component;

@Component
public class UtilisateurMapper {

    /**
     * Conversion création -> entité.
     * Le mot de passe est ignoré ici : saisi en clair dans le DTO, il sera
     * haché par le service AVANT d'être posé sur l'entité.
     */
    public Utilisateur toEntity(UtilisateurRequestDTO dto) {
        Utilisateur utilisateur = new Utilisateur();
        utilisateur.setNom(dto.getNom());
        utilisateur.setPrenom(dto.getPrenom());
        utilisateur.setEmail(dto.getEmail());
        utilisateur.setRole(dto.getRole());
        // actif = true par défaut (initialisation du champ dans l'entité)
        return utilisateur;
    }

    public UtilisateurResponseDTO toResponseDTO(Utilisateur utilisateur) {
        UtilisateurResponseDTO dto = new UtilisateurResponseDTO();
        dto.setId(utilisateur.getId());
        dto.setNom(utilisateur.getNom());
        dto.setPrenom(utilisateur.getPrenom());
        dto.setEmail(utilisateur.getEmail());
        dto.setRole(utilisateur.getRole());
        dto.setActif(utilisateur.getActif());
        dto.setClientUuid(utilisateur.getClientUuid());
        dto.setVersion(utilisateur.getVersion());
        dto.setCreatedAt(utilisateur.getCreatedAt());
        dto.setUpdatedAt(utilisateur.getUpdatedAt());
        return dto;
    }

    /**
     * Mise à jour d'une entité existante.
     * Ne touche PAS aux attributs techniques : id, clientUuid, version,
     * createdAt, updatedAt (gérés par JPA), ni au mot de passe ni à l'état
     * actif (modifiés uniquement via activer()/desactiver()).
     */
    public void updateEntity(Utilisateur utilisateur, UtilisateurUpdateDTO dto) {
        utilisateur.setNom(dto.getNom());
        utilisateur.setPrenom(dto.getPrenom());
        utilisateur.setEmail(dto.getEmail());
        utilisateur.setRole(dto.getRole());
    }
}