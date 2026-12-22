package ma.gmao.service.impl;

import lombok.RequiredArgsConstructor;
import ma.gmao.dto.utilisateur.UtilisateurEtatDTO;
import ma.gmao.dto.utilisateur.UtilisateurRequestDTO;
import ma.gmao.dto.utilisateur.UtilisateurResponseDTO;
import ma.gmao.dto.utilisateur.UtilisateurUpdateDTO;
import ma.gmao.entity.Utilisateur;
import ma.gmao.exception.ConflictException;
import ma.gmao.exception.EmailAlreadyExistsException;
import ma.gmao.exception.ResourceNotFoundException;
import ma.gmao.mapper.UtilisateurMapper;
import ma.gmao.repository.UtilisateurRepository;
import ma.gmao.service.UtilisateurService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;

@Service
@RequiredArgsConstructor
public class UtilisateurServiceImpl implements UtilisateurService {

    private final UtilisateurRepository utilisateurRepository;
    private final UtilisateurMapper utilisateurMapper;
    private final PasswordEncoder passwordEncoder;

    // Normalisation de l'adresse e-mail
    private String normaliserEmail(String email) {
        return email.trim().toLowerCase(Locale.ROOT);
    }

    // Recherche d'un utilisateur par son identifiant
    private Utilisateur trouverOuThrow(Long id) {

        return utilisateurRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Utilisateur introuvable avec l'identifiant : " + id
                ));
    }

    // Vérification de la version pour gérer les modifications concurrentes
    private void verifierVersion(
            Long versionRecue,
            Long versionCourante,
            Long id
    ) {

        if (versionRecue == null ||
                !versionRecue.equals(versionCourante)) {

            throw new ConflictException(
                    "Conflit de modification : l'utilisateur " + id
                            + " a été modifié par un autre processus. "
                            + "Rechargez la ressource et réessayez."
            );
        }
    }

    // Création d'un utilisateur
    @Override
    @Transactional
    public UtilisateurResponseDTO creer(UtilisateurRequestDTO dto) {

        String email = normaliserEmail(dto.getEmail());

        if (utilisateurRepository.existsByEmail(email)) {

            throw new EmailAlreadyExistsException(
                    "Cette adresse e-mail est déjà utilisée."
            );
        }

        Utilisateur utilisateur = utilisateurMapper.toEntity(dto);

        utilisateur.setEmail(email);

        utilisateur.setMotDePasse(
                passwordEncoder.encode(dto.getMotDePasse())
        );

        Utilisateur utilisateurEnregistre =
                utilisateurRepository.saveAndFlush(utilisateur);

        return utilisateurMapper.toResponseDTO(utilisateurEnregistre);
    }

    // Consultation de tous les utilisateurs
    @Override
    @Transactional(readOnly = true)
    public List<UtilisateurResponseDTO> consulterTous() {

        return utilisateurRepository.findAll()
                .stream()
                .map(utilisateurMapper::toResponseDTO)
                .toList();
    }

    // Consultation d'un utilisateur par son identifiant
    @Override
    @Transactional(readOnly = true)
    public UtilisateurResponseDTO consulterParId(Long id) {

        Utilisateur utilisateur = trouverOuThrow(id);

        return utilisateurMapper.toResponseDTO(utilisateur);
    }

    // Modification d'un utilisateur
    @Override
    @Transactional
    public UtilisateurResponseDTO modifier(
            Long id,
            UtilisateurUpdateDTO dto
    ) {

        Utilisateur utilisateur = trouverOuThrow(id);

        verifierVersion(
                dto.getVersion(),
                utilisateur.getVersion(),
                id
        );

        String email = normaliserEmail(dto.getEmail());

        utilisateurRepository.findByEmail(email)
                .filter(autre -> !autre.getId().equals(id))
                .ifPresent(autre -> {

                    throw new EmailAlreadyExistsException(
                            "Cette adresse e-mail est déjà utilisée "
                                    + "par un autre compte."
                    );
                });

        utilisateurMapper.updateEntity(utilisateur, dto);

        utilisateur.setEmail(email);

        Utilisateur utilisateurModifie =
                utilisateurRepository.saveAndFlush(utilisateur);

        return utilisateurMapper.toResponseDTO(utilisateurModifie);
    }

    // Activation ou désactivation d'un utilisateur
    @Override
    @Transactional
    public UtilisateurResponseDTO changerEtat(
            Long id,
            UtilisateurEtatDTO dto
    ) {

        Utilisateur utilisateur = trouverOuThrow(id);

        verifierVersion(
                dto.getVersion(),
                utilisateur.getVersion(),
                id
        );

        if (Boolean.TRUE.equals(dto.getActif())) {
            utilisateur.activer();
        } else {
            utilisateur.desactiver();
        }

        Utilisateur utilisateurModifie =
                utilisateurRepository.saveAndFlush(utilisateur);

        return utilisateurMapper.toResponseDTO(utilisateurModifie);
    }
}