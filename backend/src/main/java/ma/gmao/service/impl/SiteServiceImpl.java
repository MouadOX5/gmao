package ma.gmao.service.impl;

import lombok.RequiredArgsConstructor;
import ma.gmao.dto.site.SiteEtatDTO;
import ma.gmao.dto.site.SiteRequestDTO;
import ma.gmao.dto.site.SiteResponseDTO;
import ma.gmao.dto.site.SiteUpdateDTO;
import ma.gmao.entity.Site;
import ma.gmao.exception.ConflictException;
import ma.gmao.exception.ResourceNotFoundException;
import ma.gmao.mapper.SiteMapper;
import ma.gmao.repository.AtelierRepository;
import ma.gmao.repository.SiteRepository;
import ma.gmao.service.SiteService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SiteServiceImpl implements SiteService {

    private final SiteRepository siteRepository;
    private final AtelierRepository atelierRepository;
    private final SiteMapper siteMapper;

    private Site trouverOuThrow(Long id) {

        return siteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Site introuvable avec l'identifiant : " + id
                ));
    }

    private Site trouverAvecVerrou(Long id) {

        return siteRepository.findByIdForUpdate(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Site introuvable avec l'identifiant : " + id
                ));
    }

    private void verifierVersion(
            Long versionRecue,
            Long versionCourante
    ) {

        if (versionRecue == null ||
                !versionRecue.equals(versionCourante)) {

            throw new ConflictException(
                    "Ce site a été modifié par un autre utilisateur. "
                            + "Rechargez les données et réessayez."
            );
        }
    }

    @Override
    @Transactional
    public SiteResponseDTO creer(SiteRequestDTO dto) {

        Site site = siteMapper.toEntity(dto);

        Site siteEnregistre = siteRepository.saveAndFlush(site);

        return siteMapper.toResponseDTO(siteEnregistre);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SiteResponseDTO> consulterTous() {

        return siteRepository.findAllByOrderByNomAsc()
                .stream()
                .map(siteMapper::toResponseDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public SiteResponseDTO consulterParId(Long id) {

        Site site = trouverOuThrow(id);

        return siteMapper.toResponseDTO(site);
    }

    @Override
    @Transactional
    public SiteResponseDTO modifier(
            Long id,
            SiteUpdateDTO dto
    ) {

        Site site = trouverOuThrow(id);

        verifierVersion(
                dto.getVersion(),
                site.getVersion()
        );

        siteMapper.updateEntity(site, dto);

        Site siteModifie = siteRepository.saveAndFlush(site);

        return siteMapper.toResponseDTO(siteModifie);
    }

    @Override
    @Transactional
    public SiteResponseDTO changerEtat(Long id, SiteEtatDTO dto ) {

        Site site = trouverAvecVerrou(id);

        verifierVersion(
                dto.getVersion(),
                site.getVersion()
        );

        if (Boolean.TRUE.equals(dto.getActif())) {

            site.activer();

        } else {

            if (atelierRepository.existsBySite_IdAndActifTrue(id)) {

                throw new ConflictException(
                        "Impossible de désactiver ce site. "
                                + "Il contient encore des ateliers actifs."
                );
            }

            site.desactiver();
        }

        Site siteModifie = siteRepository.saveAndFlush(site);

        return siteMapper.toResponseDTO(siteModifie);
    }
}