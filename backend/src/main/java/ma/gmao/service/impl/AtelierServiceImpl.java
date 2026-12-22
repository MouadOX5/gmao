package ma.gmao.service.impl;

import lombok.RequiredArgsConstructor;
import ma.gmao.dto.atelier.AtelierEtatDTO;
import ma.gmao.dto.atelier.AtelierRequestDTO;
import ma.gmao.dto.atelier.AtelierResponseDTO;
import ma.gmao.dto.atelier.AtelierUpdateDTO;
import ma.gmao.entity.Atelier;
import ma.gmao.entity.Site;
import ma.gmao.exception.ConflictException;
import ma.gmao.exception.ResourceNotFoundException;
import ma.gmao.mapper.AtelierMapper;
import ma.gmao.repository.AtelierRepository;
import ma.gmao.repository.SiteRepository;
import ma.gmao.service.AtelierService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AtelierServiceImpl implements AtelierService {

    private final AtelierRepository atelierRepository;
    private final SiteRepository siteRepository;
    private final AtelierMapper atelierMapper;

    private Atelier trouverOuThrow(Long id) {

        return atelierRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Atelier introuvable avec l'identifiant : " + id
                ));
    }

    private Site trouverSiteActif(Long siteId) {

        Site site = siteRepository.findByIdForUpdate(siteId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Site introuvable avec l'identifiant : " + siteId
                ));

        if (!Boolean.TRUE.equals(site.getActif())) {

            throw new ConflictException(
                    "Le site sélectionné est désactivé."
            );
        }

        return site;
    }

    private void verifierVersion(
            Long versionRecue,
            Long versionCourante
    ) {

        if (versionRecue == null ||
                !versionRecue.equals(versionCourante)) {

            throw new ConflictException(
                    "Cet atelier a été modifié par un autre utilisateur. "
                            + "Rechargez les données et réessayez."
            );
        }
    }

    @Override
    @Transactional
    public AtelierResponseDTO creer(AtelierRequestDTO dto) {

        Site site = trouverSiteActif(dto.getSiteId());

        Atelier atelier = atelierMapper.toEntity(dto);

        site.ajouterAtelier(atelier);

        Atelier atelierEnregistre =
                atelierRepository.saveAndFlush(atelier);

        return atelierMapper.toResponseDTO(atelierEnregistre);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AtelierResponseDTO> consulterTous() {

        return atelierRepository.findAllByOrderByNomAsc()
                .stream()
                .map(atelierMapper::toResponseDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public AtelierResponseDTO consulterParId(Long id) {

        Atelier atelier = trouverOuThrow(id);

        return atelierMapper.toResponseDTO(atelier);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AtelierResponseDTO> consulterParSite(Long siteId) {

        if (!siteRepository.existsById(siteId)) {

            throw new ResourceNotFoundException(
                    "Site introuvable avec l'identifiant : " + siteId
            );
        }

        return atelierRepository.findBySite_IdOrderByNomAsc(siteId)
                .stream()
                .map(atelierMapper::toResponseDTO)
                .toList();
    }

    @Override
    @Transactional
    public AtelierResponseDTO modifier(
            Long id,
            AtelierUpdateDTO dto
    ) {

        Atelier atelier = trouverOuThrow(id);

        verifierVersion(
                dto.getVersion(),
                atelier.getVersion()
        );

        if (!atelier.getSite().getId().equals(dto.getSiteId())) {

            Site nouveauSite = trouverSiteActif(dto.getSiteId());

            Site ancienSite = atelier.getSite();

            ancienSite.getAteliers().remove(atelier);

            nouveauSite.ajouterAtelier(atelier);
        }

        atelierMapper.updateEntity(atelier, dto);

        Atelier atelierModifie =
                atelierRepository.saveAndFlush(atelier);

        return atelierMapper.toResponseDTO(atelierModifie);
    }

    @Override
    @Transactional
    public AtelierResponseDTO changerEtat(
            Long id,
            AtelierEtatDTO dto
    ) {

        Atelier atelier = trouverOuThrow(id);

        verifierVersion(
                dto.getVersion(),
                atelier.getVersion()
        );

        if (Boolean.TRUE.equals(dto.getActif())) {

            trouverSiteActif(atelier.getSite().getId());

            atelier.activer();

        } else {

            atelier.desactiver();
        }

        Atelier atelierModifie =
                atelierRepository.saveAndFlush(atelier);

        return atelierMapper.toResponseDTO(atelierModifie);
    }
}