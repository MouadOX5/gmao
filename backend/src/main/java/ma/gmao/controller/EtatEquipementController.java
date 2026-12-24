package ma.gmao.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.gmao.dto.equipement.EquipementEtatDTO;
import ma.gmao.dto.equipement.EquipementResponseDTO;
import ma.gmao.dto.equipement.HistoriqueEtatResponseDTO;
import ma.gmao.service.EtatEquipementService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/equipements")
@RequiredArgsConstructor
public class EtatEquipementController {

    private final EtatEquipementService etatEquipementService;

    @PatchMapping("/{id}/etat")
    public ResponseEntity<EquipementResponseDTO> changerEtat(
            @PathVariable Long id,
            @Valid @RequestBody EquipementEtatDTO dto
    ) {

        EquipementResponseDTO equipement =
                etatEquipementService.changerEtat(
                        id,
                        dto.getNouvelEtat(),
                        dto.getCommentaire(),
                        dto.getVersion()
                );

        return ResponseEntity.ok(equipement);
    }

    @GetMapping("/{id}/historique-etats")
    public ResponseEntity<List<HistoriqueEtatResponseDTO>>
    consulterHistorique(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(
                etatEquipementService.consulterHistorique(id)
        );
    }
}