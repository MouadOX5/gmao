package ma.gmao.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.gmao.dto.atelier.AtelierResponseDTO;
import ma.gmao.dto.site.SiteEtatDTO;
import ma.gmao.dto.site.SiteRequestDTO;
import ma.gmao.dto.site.SiteResponseDTO;
import ma.gmao.dto.site.SiteUpdateDTO;
import ma.gmao.service.AtelierService;
import ma.gmao.service.SiteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/sites")
@RequiredArgsConstructor
public class SiteController {

    private final SiteService siteService;
    private final AtelierService atelierService;

    @PostMapping
    public ResponseEntity<SiteResponseDTO> creer(
            @Valid @RequestBody SiteRequestDTO dto
    ) {

        SiteResponseDTO site = siteService.creer(dto);

        URI location = URI.create("/api/sites/" + site.getId());

        return ResponseEntity.created(location).body(site);
    }

    @GetMapping
    public ResponseEntity<List<SiteResponseDTO>> consulterTous() {

        return ResponseEntity.ok(
                siteService.consulterTous()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<SiteResponseDTO> consulterParId(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(
                siteService.consulterParId(id)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<SiteResponseDTO> modifier(
            @PathVariable Long id,
            @Valid @RequestBody SiteUpdateDTO dto
    ) {

        return ResponseEntity.ok(
                siteService.modifier(id, dto)
        );
    }

    @PatchMapping("/{id}/actif")
    public ResponseEntity<SiteResponseDTO> changerEtat(
            @PathVariable Long id,
            @Valid @RequestBody SiteEtatDTO dto
    ) {

        return ResponseEntity.ok(
                siteService.changerEtat(id, dto)
        );
    }

    @GetMapping("/{id}/ateliers")
    public ResponseEntity<List<AtelierResponseDTO>> consulterAteliers(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(
                atelierService.consulterParSite(id)
        );
    }
}