package tn.esprit.autoloc.repository;

import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.StatutReservation;
import tn.esprit.autoloc.domain.Vehicule;

@Repository
public interface IReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findByStatutAndDateFinBefore(StatutReservation statut, LocalDate date);

    boolean existsByVehiculeAndStatutAndDateDebutLessThanEqualAndDateFinGreaterThanEqual(
            Vehicule vehicule, StatutReservation statut, LocalDate debut, LocalDate fin);
}
