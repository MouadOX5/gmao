package ma.gmao.mapper;

import ma.gmao.dto.fichetechnique.FicheTechniqueRequestDTO;
import ma.gmao.dto.fichetechnique.FicheTechniqueResponseDTO;
import ma.gmao.dto.fichetechnique.FicheTechniqueUpdateDTO;
import ma.gmao.entity.FicheTechnique;
import org.springframework.stereotype.Component;

@Component
public class FicheTechniqueMapper {

    public FicheTechnique toEntity(
            FicheTechniqueRequestDTO dto
    ) {

        FicheTechnique fiche = new FicheTechnique();

        fiche.setFabricant(dto.getFabricant().strip());

        fiche.setModele(dto.getModele().strip());

        fiche.setNumeroSerie(dto.getNumeroSerie());

        fiche.setDateMiseEnService(
                dto.getDateMiseEnService()
        );

        fiche.setSpecificationsTechniques(
                dto.getSpecificationsTechniques()
        );

        fiche.setLienDocument(dto.getLienDocument());

        return fiche;
    }

    public FicheTechniqueResponseDTO toResponseDTO(
            FicheTechnique fiche
    ) {

        FicheTechniqueResponseDTO dto =
                new FicheTechniqueResponseDTO();

        dto.setId(fiche.getId());

        dto.setEquipementId(
                fiche.getEquipement().getId()
        );

        dto.setEquipementReference(
                fiche.getEquipement().getReference()
        );

        dto.setEquipementNom(
                fiche.getEquipement().getNom()
        );

        dto.setEquipementEtat(
                fiche.getEquipement().getEtat()
        );

        dto.setFabricant(fiche.getFabricant());

        dto.setModele(fiche.getModele());

        dto.setNumeroSerie(fiche.getNumeroSerie());

        dto.setDateMiseEnService(
                fiche.getDateMiseEnService()
        );

        dto.setSpecificationsTechniques(
                fiche.getSpecificationsTechniques()
        );

        dto.setLienDocument(fiche.getLienDocument());

        dto.setVersion(fiche.getVersion());

        dto.setCreatedAt(fiche.getCreatedAt());

        dto.setUpdatedAt(fiche.getUpdatedAt());

        return dto;
    }

    public void updateEntity(
            FicheTechnique fiche,
            FicheTechniqueUpdateDTO dto
    ) {

        fiche.setFabricant(dto.getFabricant().strip());

        fiche.setModele(dto.getModele().strip());

        fiche.setNumeroSerie(dto.getNumeroSerie());

        fiche.setDateMiseEnService(
                dto.getDateMiseEnService()
        );

        fiche.setSpecificationsTechniques(
                dto.getSpecificationsTechniques()
        );

        fiche.setLienDocument(dto.getLienDocument());
    }
}