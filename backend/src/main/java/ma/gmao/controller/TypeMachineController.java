package ma.gmao.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ma.gmao.dto.typemachine.TypeMachineRequestDTO;
import ma.gmao.dto.typemachine.TypeMachineResponseDTO;
import ma.gmao.dto.typemachine.TypeMachineUpdateDTO;
import ma.gmao.service.TypeMachineService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/types-machines")
@RequiredArgsConstructor
public class TypeMachineController {

    private final TypeMachineService typeMachineService;

    @PostMapping
    public ResponseEntity<TypeMachineResponseDTO> creer(
            @Valid @RequestBody TypeMachineRequestDTO dto
    ) {

        TypeMachineResponseDTO typeMachine =
                typeMachineService.creer(dto);

        URI location = URI.create(
                "/api/types-machines/" + typeMachine.getId()
        );

        return ResponseEntity.created(location)
                .body(typeMachine);
    }

    @GetMapping
    public ResponseEntity<List<TypeMachineResponseDTO>>
    consulterTous() {

        return ResponseEntity.ok(
                typeMachineService.consulterTous()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<TypeMachineResponseDTO> consulterParId(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(
                typeMachineService.consulterParId(id)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<TypeMachineResponseDTO> modifier(
            @PathVariable Long id,
            @Valid @RequestBody TypeMachineUpdateDTO dto
    ) {

        return ResponseEntity.ok(
                typeMachineService.modifier(id, dto)
        );
    }
}