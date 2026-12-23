package ma.gmao.service.impl;

import lombok.RequiredArgsConstructor;
import ma.gmao.dto.typemachine.TypeMachineRequestDTO;
import ma.gmao.dto.typemachine.TypeMachineResponseDTO;
import ma.gmao.dto.typemachine.TypeMachineUpdateDTO;
import ma.gmao.entity.TypeMachine;
import ma.gmao.exception.ConflictException;
import ma.gmao.exception.ResourceNotFoundException;
import ma.gmao.mapper.TypeMachineMapper;
import ma.gmao.repository.TypeMachineRepository;
import ma.gmao.service.TypeMachineService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TypeMachineServiceImpl
        implements TypeMachineService {

    private final TypeMachineRepository typeMachineRepository;

    private final TypeMachineMapper typeMachineMapper;

    private TypeMachine trouverOuThrow(Long id) {

        return typeMachineRepository.findById(id)
                .orElseThrow(
                        () -> new ResourceNotFoundException(
                                "Type de machine introuvable avec l'identifiant : "
                                        + id
                        )
                );
    }

    private String normaliserLibelle(String libelle) {
        return libelle.strip();
    }

    private void verifierVersion(
            Long versionRecue,
            Long versionCourante
    ) {

        if (versionRecue == null ||
                !versionRecue.equals(versionCourante)) {

            throw new ConflictException(
                    "Ce type de machine a été modifié par un autre utilisateur. "
                            + "Veuillez actualiser les données."
            );
        }
    }

    private void verifierUniciteCreation(String libelle) {

        if (typeMachineRepository.existsByLibelleNormalise(libelle)) {

            throw new ConflictException(
                    "Un type de machine avec ce libellé existe déjà."
            );
        }
    }

    private void verifierUniciteModification(
            String libelle,
            Long id
    ) {

        if (typeMachineRepository
                .existsByLibelleNormaliseAndIdNot(libelle, id)) {

            throw new ConflictException(
                    "Un autre type de machine avec ce libellé existe déjà."
            );
        }
    }

    @Override
    @Transactional
    public TypeMachineResponseDTO creer(
            TypeMachineRequestDTO dto
    ) {

        String libelle = normaliserLibelle(dto.getLibelle());

        verifierUniciteCreation(libelle);

        TypeMachine typeMachine =
                typeMachineMapper.toEntity(dto);

        typeMachine.setLibelle(libelle);

        TypeMachine typeMachineEnregistre =
                typeMachineRepository.saveAndFlush(typeMachine);

        return typeMachineMapper.toResponseDTO(
                typeMachineEnregistre
        );
    }

    @Override
    @Transactional(readOnly = true)
    public List<TypeMachineResponseDTO> consulterTous() {

        return typeMachineRepository
                .findAllByOrderByLibelleAsc()
                .stream()
                .map(typeMachineMapper::toResponseDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public TypeMachineResponseDTO consulterParId(Long id) {

        TypeMachine typeMachine = trouverOuThrow(id);

        return typeMachineMapper.toResponseDTO(typeMachine);
    }

    @Override
    @Transactional
    public TypeMachineResponseDTO modifier(
            Long id,
            TypeMachineUpdateDTO dto
    ) {

        TypeMachine typeMachine = trouverOuThrow(id);

        verifierVersion(
                dto.getVersion(),
                typeMachine.getVersion()
        );

        String libelle = normaliserLibelle(dto.getLibelle());

        verifierUniciteModification(libelle, id);

        typeMachineMapper.updateEntity(typeMachine, dto);

        typeMachine.setLibelle(libelle);

        TypeMachine typeMachineModifie =
                typeMachineRepository.saveAndFlush(typeMachine);

        return typeMachineMapper.toResponseDTO(
                typeMachineModifie
        );
    }
}