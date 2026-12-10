package tn.esprit.autoloc.service;

import java.time.LocalDate;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.StatutReservation;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.repository.IReservationRepository;

@Slf4j
@Service
@RequiredArgsConstructor
public class VehiculeSchedulerService {

    private final IReservationRepository reservationRepository;

    // Tous les jours à 1h00
    @Scheduled(cron = "0 0 1 * * *")
    @Transactional
    public void cloturerLocationsTerminees() {
        LocalDate aujourdhui = LocalDate.now();
        List<Reservation> reservations = reservationRepository
                .findByStatutAndDateFinBefore(StatutReservation.CONFIRMEE, aujourdhui);

        for (Reservation reservation : reservations) {
            reservation.setStatut(StatutReservation.TERMINEE);

            Vehicule vehicule = reservation.getVehicule();
            // Un véhicule en maintenance ou déjà reloué aujourd'hui garde son statut
            if (vehicule != null
                    && vehicule.getStatut() != StatutVehicule.MAINTENANCE
                    && !reservationRepository
                            .existsByVehiculeAndStatutAndDateDebutLessThanEqualAndDateFinGreaterThanEqual(
                                    vehicule, StatutReservation.CONFIRMEE, aujourdhui, aujourdhui)) {
                vehicule.setStatut(StatutVehicule.DISPONIBLE);
            }
        }
        // Les entités sont managées : les changements sont enregistrés à la fin de la transaction
        log.info("{} location(s) clôturée(s)", reservations.size());
    }
}
