package ma.gmao.service;

import ma.gmao.dto.equipement.EquipementRequestDTO;
import ma.gmao.dto.equipement.EquipementResponseDTO;
import ma.gmao.dto.equipement.EquipementUpdateDTO;

import java.util.List;

public interface EquipementService {

    EquipementResponseDTO creer(
            EquipementRequestDTO dto
    );

    List<EquipementResponseDTO> consulterTous();

    EquipementResponseDTO consulterParId(Long id);

    EquipementResponseDTO modifier(
            Long id,
            EquipementUpdateDTO dto
    );
}