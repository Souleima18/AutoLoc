package tn.esprit.autoloc.repository;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.web.dto.AgenceRevenueDTO;

public interface IAgenceRepository extends JpaRepository<Agence, Long> {
    List<Agence> findDistinctByVehicules_Reservations_Contrat_MontantTotalGreaterThan(BigDecimal montant);

    @Query("""
            select new tn.esprit.autoloc.web.dto.AgenceRevenueDTO(
                a.idAgence, a.nom, sum(c.montantTotal))
            from Agence a
            join a.vehicules v
            join v.reservations r
            join r.contrat c
            group by a.idAgence, a.nom
            order by a.nom
            """)
    List<AgenceRevenueDTO> findRevenueByAgency();
}