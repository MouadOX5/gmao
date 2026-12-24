package ma.gmao.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.gmao.dto.fichetechnique.FicheTechniqueRequestDTO;
import ma.gmao.dto.fichetechnique.FicheTechniqueResponseDTO;
import ma.gmao.dto.fichetechnique.FicheTechniqueUpdateDTO;
import ma.gmao.service.FicheTechniqueService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
@RequestMapping("/api/equipements/{equipementId}/fiche-technique")
@RequiredArgsConstructor
public class FicheTechniqueController {

    private final FicheTechniqueService ficheTechniqueService;

    @PostMapping
    public ResponseEntity<FicheTechniqueResponseDTO> creer(
            @PathVariable Long equipementId,
            @Valid @RequestBody FicheTechniqueRequestDTO dto
    ) {

        FicheTechniqueResponseDTO fiche =
                ficheTechniqueService.creer(
                        equipementId,
                        dto
                );

        URI location = URI.create(
                "/api/equipements/"
                        + equipementId
                        + "/fiche-technique"
        );

        return ResponseEntity.created(location)
                .body(fiche);
    }

    @GetMapping
    public ResponseEntity<FicheTechniqueResponseDTO>
    consulterParEquipement(
            @PathVariable Long equipementId
    ) {

        return ResponseEntity.ok(
                ficheTechniqueService.consulterParEquipement(
                        equipementId
                )
        );
    }

    @PutMapping
    public ResponseEntity<FicheTechniqueResponseDTO> modifier(
            @PathVariable Long equipementId,
            @Valid @RequestBody FicheTechniqueUpdateDTO dto
    ) {

        return ResponseEntity.ok(
                ficheTechniqueService.modifier(
                        equipementId,
                        dto
                )
        );
    }
}