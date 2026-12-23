package ma.gmao.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.gmao.dto.equipement.EquipementRequestDTO;
import ma.gmao.dto.equipement.EquipementResponseDTO;
import ma.gmao.dto.equipement.EquipementUpdateDTO;
import ma.gmao.service.EquipementService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/equipements")
@RequiredArgsConstructor
public class EquipementController {

    private final EquipementService equipementService;

    @PostMapping
    public ResponseEntity<EquipementResponseDTO> creer(
            @Valid @RequestBody EquipementRequestDTO dto
    ) {

        EquipementResponseDTO equipement =
                equipementService.creer(dto);

        URI location = URI.create(
                "/api/equipements/" + equipement.getId()
        );

        return ResponseEntity.created(location)
                .body(equipement);
    }

    @GetMapping
    public ResponseEntity<List<EquipementResponseDTO>>
    consulterTous() {

        return ResponseEntity.ok(
                equipementService.consulterTous()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<EquipementResponseDTO> consulterParId(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(
                equipementService.consulterParId(id)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<EquipementResponseDTO> modifier(
            @PathVariable Long id,
            @Valid @RequestBody EquipementUpdateDTO dto
    ) {

        return ResponseEntity.ok(
                equipementService.modifier(id, dto)
        );
    }
}