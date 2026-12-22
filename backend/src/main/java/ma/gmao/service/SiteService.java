package ma.gmao.service;

import ma.gmao.dto.site.SiteEtatDTO;
import ma.gmao.dto.site.SiteRequestDTO;
import ma.gmao.dto.site.SiteResponseDTO;
import ma.gmao.dto.site.SiteUpdateDTO;

import java.util.List;

public interface SiteService {

    SiteResponseDTO creer(SiteRequestDTO dto);

    List<SiteResponseDTO> consulterTous();

    SiteResponseDTO consulterParId(Long id);

    SiteResponseDTO modifier(
            Long id,
            SiteUpdateDTO dto
    );

    SiteResponseDTO changerEtat(
            Long id,
            SiteEtatDTO dto
    );
}