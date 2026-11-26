package tn.zynix.zynix.scheduler;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.zynix.zynix.entity.Reservation;
import tn.zynix.zynix.entity.enums.StatutReservation;
import tn.zynix.zynix.entity.enums.StatutVehicle;
import tn.zynix.zynix.repository.ReservationRepository;

import java.time.LocalDate;
import java.util.List;

/**
 * Service planifié chargé, chaque nuit à 01h00, de :
 * <ol>
 *   <li>Marquer {@code StatutReservation.TERMINEE} toutes les réservations
 *       confirmées dont la date de fin est passée.</li>
 *   <li>Remettre le véhicule associé au statut {@code StatutVehicle.DISPONIBLE}.</li>
 * </ol>
 *
 * <p>Le cron {@code "0 0 1 * * *"} se décompose ainsi :</p>
 * <pre>
 *  sec  min  heure  jour_mois  mois  jour_semaine
 *   0    0     1       *         *       *
 * </pre>
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class VehiculeSchedulerService {

    private final ReservationRepository reservationRepository;

    /**
     * Clôture les locations terminées et libère les véhicules concernés.
     * S'exécute tous les jours à 01h00 du matin.
     */
    @Transactional
    @Scheduled(cron = "0 0 1 * * *")
    public void cloturerLocationsTerminees() {

        LocalDate aujourd_hui = LocalDate.now();

        log.info("[VehiculeScheduler] Lancement – clôture des locations dont la date de fin < {}",
                aujourd_hui);

        List<Reservation> reservationsTerminees =
                reservationRepository.findReservationsTerminees(
                        StatutReservation.CONFIRMEE,
                        aujourd_hui
                );

        if (reservationsTerminees.isEmpty()) {
            log.info("[VehiculeScheduler] Aucune location à clôturer ce jour.");
            return;
        }

        log.info("[VehiculeScheduler] {} location(s) à clôturer :", reservationsTerminees.size());

        for (Reservation reservation : reservationsTerminees) {

            // 1. Fermer la réservation
            reservation.setStatut(StatutReservation.TERMINEE);

            // 2. Remettre le véhicule disponible
            reservation.getVehicule().setStatut(StatutVehicle.DISPONIBLE);

            log.info(
                    "  → Réservation #{} clôturée | Véhicule {} {} [{}] remis à DISPONIBLE",
                    reservation.getIdReservation(),
                    reservation.getVehicule().getMarque(),
                    reservation.getVehicule().getModele(),
                    reservation.getVehicule().getImmatriculation()
            );
        }

        // La transaction @Transactional persiste automatiquement les changements
        // grâce au dirty-checking de JPA — pas besoin d'appel explicite à save().
        log.info("[VehiculeScheduler] Clôture terminée : {} réservation(s) traitée(s).",
                reservationsTerminees.size());
    }
}
