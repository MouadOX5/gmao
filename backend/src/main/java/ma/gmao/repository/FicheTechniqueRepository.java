package ma.gmao.repository;

import ma.gmao.entity.FicheTechnique;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FicheTechniqueRepository
        extends JpaRepository<FicheTechnique, Long> {

    boolean existsByEquipement_Id(Long equipementId);

    @EntityGraph(
            attributePaths = {
                    "equipement"
            }
    )
    Optional<FicheTechnique> findByEquipement_Id(
            Long equipementId
    );
}