package ma.gmao.dto.typemachine;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
public class TypeMachineResponseDTO {

    private Long id;

    private String libelle;

    private String description;

    private String caracteristiques;

    private UUID clientUuid;

    private Long version;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}