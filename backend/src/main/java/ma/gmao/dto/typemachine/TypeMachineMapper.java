package ma.gmao.mapper;

import ma.gmao.dto.typemachine.TypeMachineRequestDTO;
import ma.gmao.dto.typemachine.TypeMachineResponseDTO;
import ma.gmao.dto.typemachine.TypeMachineUpdateDTO;
import ma.gmao.entity.TypeMachine;
import org.springframework.stereotype.Component;

@Component
public class TypeMachineMapper {

    public TypeMachine toEntity(TypeMachineRequestDTO dto) {

        TypeMachine typeMachine = new TypeMachine();

        typeMachine.setLibelle(dto.getLibelle());
        typeMachine.setDescription(dto.getDescription());
        typeMachine.setCaracteristiques(dto.getCaracteristiques());

        return typeMachine;
    }

    public TypeMachineResponseDTO toResponseDTO(
            TypeMachine typeMachine
    ) {

        TypeMachineResponseDTO dto = new TypeMachineResponseDTO();

        dto.setId(typeMachine.getId());
        dto.setLibelle(typeMachine.getLibelle());
        dto.setDescription(typeMachine.getDescription());
        dto.setCaracteristiques(typeMachine.getCaracteristiques());
        dto.setClientUuid(typeMachine.getClientUuid());
        dto.setVersion(typeMachine.getVersion());
        dto.setCreatedAt(typeMachine.getCreatedAt());
        dto.setUpdatedAt(typeMachine.getUpdatedAt());

        return dto;
    }

    public void updateEntity(
            TypeMachine typeMachine,
            TypeMachineUpdateDTO dto
    ) {

        typeMachine.setLibelle(dto.getLibelle());
        typeMachine.setDescription(dto.getDescription());
        typeMachine.setCaracteristiques(dto.getCaracteristiques());
    }
}