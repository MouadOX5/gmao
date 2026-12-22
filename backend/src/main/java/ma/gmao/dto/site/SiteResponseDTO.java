package ma.gmao.dto.site;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
public class SiteResponseDTO {

    private Long id;

    private String nom;

    private String adresse;

    private Boolean actif;

    private UUID clientUuid;

    private Long version;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}