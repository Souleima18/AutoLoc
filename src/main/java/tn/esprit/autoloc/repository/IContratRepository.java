package tn.esprit.autoloc.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.domain.Contrat;

public interface IContratRepository extends JpaRepository<Contrat, Long> {
    List<Contrat> findByReservation_Client_NomIgnoreCaseAndReservation_Client_PrenomIgnoreCase(
            String nom, String prenom);

    @Query("""
            select c from Contrat c
            join c.reservation r
            where r.dateFin >= CURRENT_DATE
              and function('timestampdiff', SECOND, CURRENT_TIMESTAMP, r.dateFin) between 0 and :seconds
            order by r.dateFin asc
            """)
    List<Contrat> findExpiringWithinSeconds(@Param("seconds") long seconds);
}