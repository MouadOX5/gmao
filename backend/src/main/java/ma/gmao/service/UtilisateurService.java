package ma.gmao.service;

import ma.gmao.dto.utilisateur.UtilisateurEtatDTO;
import ma.gmao.dto.utilisateur.UtilisateurRequestDTO;
import ma.gmao.dto.utilisateur.UtilisateurResponseDTO;
import ma.gmao.dto.utilisateur.UtilisateurUpdateDTO;

import java.util.List;

public interface UtilisateurService {

    UtilisateurResponseDTO creer(UtilisateurRequestDTO dto);

    List<UtilisateurResponseDTO> consulterTous();

    UtilisateurResponseDTO consulterParId(Long id);

    UtilisateurResponseDTO modifier(Long id, UtilisateurUpdateDTO dto);

    UtilisateurResponseDTO changerEtat(Long id, UtilisateurEtatDTO dto);
}