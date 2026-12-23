package ma.gmao.repository;

import ma.gmao.entity.TypeMachine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TypeMachineRepository
        extends JpaRepository<TypeMachine, Long> {

    List<TypeMachine> findAllByOrderByLibelleAsc();

    @Query(
            value = """
                    SELECT EXISTS (
                        SELECT 1
                        FROM types_machines
                        WHERE LOWER(BTRIM(libelle)) =
                              LOWER(BTRIM(:libelle))
                    )
                    """,
            nativeQuery = true
    )
    boolean existsByLibelleNormalise(
            @Param("libelle") String libelle
    );

    @Query(
            value = """
                    SELECT EXISTS (
                        SELECT 1
                        FROM types_machines
                        WHERE LOWER(BTRIM(libelle)) =
                              LOWER(BTRIM(:libelle))
                        AND id <> :id
                    )
                    """,
            nativeQuery = true
    )
    boolean existsByLibelleNormaliseAndIdNot(
            @Param("libelle") String libelle,
            @Param("id") Long id
    );
}