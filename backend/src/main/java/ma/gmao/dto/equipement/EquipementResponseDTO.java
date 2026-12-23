package ma.gmao.dto.equipement;

import lombok.Getter;
import lombok.Setter;
import ma.gmao.enums.EtatEquipement;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
public class EquipementResponseDTO {

    private Long id;

    private String reference;

    private String nom;

    private String description;

    private EtatEquipement etat;

    private Long atelierId;

    private String atelierNom;

    private Long siteId;

    private String siteNom;

    private Long typeMachineId;

    private String typeMachineLibelle;

    private UUID clientUuid;

    private Long version;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}