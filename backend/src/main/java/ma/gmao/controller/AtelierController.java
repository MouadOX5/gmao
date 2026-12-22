package ma.gmao.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.gmao.dto.atelier.AtelierEtatDTO;
import ma.gmao.dto.atelier.AtelierRequestDTO;
import ma.gmao.dto.atelier.AtelierResponseDTO;
import ma.gmao.dto.atelier.AtelierUpdateDTO;
import ma.gmao.service.AtelierService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/ateliers")
@RequiredArgsConstructor
public class AtelierController {

    private final AtelierService atelierService;

    @PostMapping
    public ResponseEntity<AtelierResponseDTO> creer(
            @Valid @RequestBody AtelierRequestDTO dto
    ) {

        AtelierResponseDTO atelier = atelierService.creer(dto);

        URI location = URI.create(
                "/api/ateliers/" + atelier.getId()
        );

        return ResponseEntity.created(location).body(atelier);
    }

    @GetMapping
    public ResponseEntity<List<AtelierResponseDTO>> consulterTous() {

        return ResponseEntity.ok(
                atelierService.consulterTous()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<AtelierResponseDTO> consulterParId(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(
                atelierService.consulterParId(id)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<AtelierResponseDTO> modifier(
            @PathVariable Long id,
            @Valid @RequestBody AtelierUpdateDTO dto
    ) {

        return ResponseEntity.ok(
                atelierService.modifier(id, dto)
        );
    }

    @PatchMapping("/{id}/actif")
    public ResponseEntity<AtelierResponseDTO> changerEtat(
            @PathVariable Long id,
            @Valid @RequestBody AtelierEtatDTO dto
    ) {

        return ResponseEntity.ok(
                atelierService.changerEtat(id, dto)
        );
    }
}