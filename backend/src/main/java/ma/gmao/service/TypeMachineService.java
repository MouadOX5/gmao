package ma.gmao.service;

import ma.gmao.dto.typemachine.TypeMachineRequestDTO;
import ma.gmao.dto.typemachine.TypeMachineResponseDTO;
import ma.gmao.dto.typemachine.TypeMachineUpdateDTO;

import java.util.List;

public interface TypeMachineService {

    TypeMachineResponseDTO creer(
            TypeMachineRequestDTO dto
    );

    List<TypeMachineResponseDTO> consulterTous();

    TypeMachineResponseDTO consulterParId(Long id);

    TypeMachineResponseDTO modifier(
            Long id,
            TypeMachineUpdateDTO dto
    );
}