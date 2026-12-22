package ma.gmao.repository;

import ma.gmao.entity.Atelier;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AtelierRepository
        extends JpaRepository<Atelier, Long> {

    @EntityGraph(attributePaths = "site")
    List<Atelier> findAllByOrderByNomAsc();

    @EntityGraph(attributePaths = "site")
    List<Atelier> findBySite_IdOrderByNomAsc(Long siteId);

    boolean existsBySite_IdAndActifTrue(Long siteId);
}