package ma.gmao.dto.atelier;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
public class AtelierResponseDTO {

    private Long id;

    private String nom;

    private String description;

    private Boolean actif;

    private Long siteId;

    private String siteNom;

    private UUID clientUuid;

    private Long version;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}