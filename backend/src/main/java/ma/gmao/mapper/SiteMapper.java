package ma.gmao.mapper;

import ma.gmao.dto.site.SiteRequestDTO;
import ma.gmao.dto.site.SiteResponseDTO;
import ma.gmao.dto.site.SiteUpdateDTO;
import ma.gmao.entity.Site;
import org.springframework.stereotype.Component;

@Component
public class SiteMapper {

    public Site toEntity(SiteRequestDTO dto) {

        Site site = new Site();

        site.setNom(dto.getNom().strip());
        site.setAdresse(dto.getAdresse().strip());

        return site;
    }

    public SiteResponseDTO toResponseDTO(Site site) {

        SiteResponseDTO dto = new SiteResponseDTO();

        dto.setId(site.getId());
        dto.setNom(site.getNom());
        dto.setAdresse(site.getAdresse());
        dto.setActif(site.getActif());
        dto.setClientUuid(site.getClientUuid());
        dto.setVersion(site.getVersion());
        dto.setCreatedAt(site.getCreatedAt());
        dto.setUpdatedAt(site.getUpdatedAt());

        return dto;
    }

    public void updateEntity(Site site, SiteUpdateDTO dto) {

        site.setNom(dto.getNom().strip());
        site.setAdresse(dto.getAdresse().strip());
    }
}