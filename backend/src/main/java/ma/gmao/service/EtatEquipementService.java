package ma.gmao.service;

import ma.gmao.dto.equipement.EquipementResponseDTO;
import ma.gmao.dto.equipement.HistoriqueEtatResponseDTO;
import ma.gmao.enums.EtatEquipement;

import java.util.List;

public interface EtatEquipementService {

    EquipementResponseDTO changerEtat(
            Long equipementId,
            EtatEquipement nouvelEtat,
            String commentaire,
            Long version
    );

    List<HistoriqueEtatResponseDTO> consulterHistorique(
            Long equipementId
    );
}