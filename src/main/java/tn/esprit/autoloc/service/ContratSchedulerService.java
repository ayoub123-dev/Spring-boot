package tn.esprit.autoloc.service;

import java.time.LocalDate;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.StatutReservation;
import tn.esprit.autoloc.repository.IContratRepository;

@Slf4j
@Service
@RequiredArgsConstructor
public class ContratSchedulerService {

    private final IContratRepository contratRepository;

    // Du lundi au vendredi à 7h00
    @Scheduled(cron = "0 0 7 * * MON-FRI")
    @Transactional(readOnly = true)
    public void identifierContratsArrivantAEcheance() {
        LocalDate aujourdhui = LocalDate.now();
        List<Contrat> contrats = contratRepository.findByReservationStatutAndReservationDateFinBetween(
                StatutReservation.CONFIRMEE, aujourdhui, aujourdhui.plusDays(2));

        log.info("{} contrat(s) arrivant à échéance sous 48 heures", contrats.size());
        contrats.forEach(c -> log.info("Contrat {} : échéance le {}",
                c.getIdContrat(), c.getReservation().getDateFin()));
    }
}
