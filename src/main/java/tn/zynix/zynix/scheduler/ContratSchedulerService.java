package tn.zynix.zynix.scheduler;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import tn.zynix.zynix.entity.Contrat;
import tn.zynix.zynix.repository.ContratRepository;

import java.time.LocalDate;
import java.util.List;

/**
 * Service planifié chargé d'identifier chaque jour ouvré (lun–ven) à 7h00
 * les contrats dont la location arrive à échéance dans les 48 heures.
 *
 * <p>Le cron {@code "0 0 7 * * MON-FRI"} se décompose ainsi :</p>
 * <pre>
 *  sec  min  heure  jour_mois  mois  jour_semaine
 *   0    0     7       *         *      MON-FRI
 * </pre>
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ContratSchedulerService {

    private final ContratRepository contratRepository;

    /**
     * Identifie les contrats arrivant à échéance dans les 48 heures.
     * S'exécute du lundi au vendredi à 07h00.
     */
    @Scheduled(cron = "0 0 7 * * MON-FRI")
    public void alerterContratsExpirantBientot() {

        LocalDate aujourd_hui = LocalDate.now();
        LocalDate dans48h     = aujourd_hui.plusDays(2);

        log.info("[ContratScheduler] Lancement – recherche des contrats expirant entre {} et {}",
                aujourd_hui, dans48h);

        List<Contrat> contratsExpires =
                contratRepository.findContratsExpirantAvant(aujourd_hui, dans48h);

        if (contratsExpires.isEmpty()) {
            log.info("[ContratScheduler] Aucun contrat n'arrive à échéance dans les 48 heures.");
            return;
        }

        log.warn("[ContratScheduler] {} contrat(s) arrivent à échéance dans les 48 heures :",
                contratsExpires.size());

        contratsExpires.forEach(contrat -> {
            var reservation = contrat.getReservation();
            log.warn(
                    "  → Contrat #{} | Réservation #{} | Client : {} {} | Véhicule : {} {} | Fin le : {}",
                    contrat.getIdContrat(),
                    reservation.getIdReservation(),
                    reservation.getClient().getNom(),
                    reservation.getClient().getPrenom(),
                    reservation.getVehicule().getMarque(),
                    reservation.getVehicule().getModele(),
                    reservation.getDateFin()
            );
        });
    }
}
