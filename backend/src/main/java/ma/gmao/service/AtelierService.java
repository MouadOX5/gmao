package ma.gmao.service;

import ma.gmao.dto.atelier.AtelierEtatDTO;
import ma.gmao.dto.atelier.AtelierRequestDTO;
import ma.gmao.dto.atelier.AtelierResponseDTO;
import ma.gmao.dto.atelier.AtelierUpdateDTO;

import java.util.List;

public interface AtelierService {

    AtelierResponseDTO creer(AtelierRequestDTO dto);

    List<AtelierResponseDTO> consulterTous();

    AtelierResponseDTO consulterParId(Long id);

    List<AtelierResponseDTO> consulterParSite(Long siteId);

    AtelierResponseDTO modifier(
            Long id,
            AtelierUpdateDTO dto
    );

    AtelierResponseDTO changerEtat(
            Long id,
            AtelierEtatDTO dto
    );
}