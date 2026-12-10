package tn.esprit.autoloc.repository;

import java.util.Optional;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutReservation;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {
    boolean existsByAgence_IdAgence(Long agenceId);
    Optional<Vehicule> findByImmatriculationIgnoreCase(String immatriculation);

    @Query("""
            select distinct v from Vehicule v
            join v.agence a
            where lower(a.ville) = lower(:ville)
              and v.categorie = :categorie
              and v.statut = :statutDisponible
              and not exists (
                  select r.idReservation from Reservation r
                  where r.vehicule = v
                    and r.statut in :statutsOccupants
                    and r.dateDebut <= :dateFin
                    and r.dateFin >= :dateDebut
              )
            order by v.idVehicule
            """)
    List<Vehicule> findAvailableForPeriod(
            @Param("ville") String ville,
            @Param("categorie") CategorieVehicule categorie,
            @Param("dateDebut") LocalDate dateDebut,
            @Param("dateFin") LocalDate dateFin,
            @Param("statutDisponible") StatutVehicule statutDisponible,
            @Param("statutsOccupants") List<StatutReservation> statutsOccupants);
}