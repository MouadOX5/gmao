package ma.gmao.service;

import ma.gmao.dto.fichetechnique.FicheTechniqueRequestDTO;
import ma.gmao.dto.fichetechnique.FicheTechniqueResponseDTO;
import ma.gmao.dto.fichetechnique.FicheTechniqueUpdateDTO;

public interface FicheTechniqueService {

    FicheTechniqueResponseDTO creer(
            Long equipementId,
            FicheTechniqueRequestDTO dto
    );

    FicheTechniqueResponseDTO consulterParEquipement(
            Long equipementId
    );

    FicheTechniqueResponseDTO modifier(
            Long equipementId,
            FicheTechniqueUpdateDTO dto
    );
}