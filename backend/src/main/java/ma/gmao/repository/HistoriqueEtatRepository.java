package ma.gmao.repository;

import ma.gmao.entity.HistoriqueEtat;
import org.springframework.data.repository.Repository;

import java.util.List;

public interface HistoriqueEtatRepository
        extends Repository<HistoriqueEtat, Long> {

    <S extends HistoriqueEtat> S save(S historiqueEtat);

    List<HistoriqueEtat>
    findByEquipement_IdOrderByVersionEquipementDesc(
            Long equipementId
    );
}