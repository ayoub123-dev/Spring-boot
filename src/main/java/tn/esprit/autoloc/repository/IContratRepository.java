package tn.esprit.autoloc.repository;

import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.StatutReservation;

@Repository
public interface IContratRepository extends JpaRepository<Contrat, Long> {

    List<Contrat> findByReservationStatutAndReservationDateFinBetween(
            StatutReservation statut, LocalDate debut, LocalDate fin);
}
