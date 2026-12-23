package ma.gmao.repository;

import ma.gmao.entity.Equipement;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EquipementRepository
        extends JpaRepository<Equipement, Long> {

    @Override
    @EntityGraph(
            attributePaths = {
                    "atelier",
                    "atelier.site",
                    "typeMachine"
            }
    )
    Optional<Equipement> findById(Long id);

    @EntityGraph(
            attributePaths = {
                    "atelier",
                    "atelier.site",
                    "typeMachine"
            }
    )
    List<Equipement> findAllByOrderByNomAsc();

    @Query(
            value = """
                    SELECT EXISTS (
                        SELECT 1
                        FROM equipements
                        WHERE LOWER(BTRIM(reference)) =
                              LOWER(BTRIM(:reference))
                    )
                    """,
            nativeQuery = true
    )
    boolean existsByReferenceNormalisee(
            @Param("reference") String reference
    );

    @Query(
            value = """
                    SELECT EXISTS (
                        SELECT 1
                        FROM equipements
                        WHERE LOWER(BTRIM(reference)) =
                              LOWER(BTRIM(:reference))
                        AND id <> :id
                    )
                    """,
            nativeQuery = true
    )
    boolean existsByReferenceNormaliseeAndIdNot(
            @Param("reference") String reference,
            @Param("id") Long id
    );
}