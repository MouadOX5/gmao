package ma.gmao.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.gmao.dto.utilisateur.UtilisateurEtatDTO;
import ma.gmao.dto.utilisateur.UtilisateurRequestDTO;
import ma.gmao.dto.utilisateur.UtilisateurResponseDTO;
import ma.gmao.dto.utilisateur.UtilisateurUpdateDTO;
import ma.gmao.service.UtilisateurService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/utilisateurs")
@RequiredArgsConstructor
public class UtilisateurController {

    private final UtilisateurService utilisateurService;

    // POST /api/utilisateurs — Création (201)
    @PostMapping
    public ResponseEntity<UtilisateurResponseDTO> creer(@Valid @RequestBody UtilisateurRequestDTO dto) {
        UtilisateurResponseDTO cree = utilisateurService.creer(dto);
        URI location = URI.create("/api/utilisateurs/" + cree.getId());
        return ResponseEntity.created(location).body(cree);
    }

    // GET /api/utilisateurs — Liste (200)
    @GetMapping
    public ResponseEntity<List<UtilisateurResponseDTO>> consulterTous() {
        return ResponseEntity.ok(utilisateurService.consulterTous());
    }

    // GET /api/utilisateurs/{id} — Détail (200 / 404)
    @GetMapping("/{id}")
    public ResponseEntity<UtilisateurResponseDTO> consulterParId(@PathVariable Long id) {
        return ResponseEntity.ok(utilisateurService.consulterParId(id));
    }

    // PUT /api/utilisateurs/{id} — Modification (200 / 404 / 409)
    @PutMapping("/{id}")
    public ResponseEntity<UtilisateurResponseDTO> modifier(
            @PathVariable Long id,
            @Valid @RequestBody UtilisateurUpdateDTO dto) {
        return ResponseEntity.ok(utilisateurService.modifier(id, dto));
    }

    // PATCH /api/utilisateurs/{id}/actif — Activation / désactivation (200 / 404 / 409)
    @PatchMapping("/{id}/actif")
    public ResponseEntity<UtilisateurResponseDTO> changerEtat(
            @PathVariable Long id,
            @Valid @RequestBody UtilisateurEtatDTO dto) {
        return ResponseEntity.ok(utilisateurService.changerEtat(id, dto));
    }
}