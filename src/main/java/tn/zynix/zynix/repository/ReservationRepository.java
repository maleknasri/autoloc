package tn.zynix.zynix.repository;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.zynix.zynix.entity.Reservation;
import tn.zynix.zynix.entity.enums.StatutReservation;

import java.time.LocalDate;
import java.util.List;

public interface ReservationRepository
        extends JpaRepository<Reservation, Long> {

    /**
     * Requête keyword : liste des réservations d'un client donné pour un véhicule donné
     * dont la date de fin est comprise entre deux dates, ordonnée par date de fin décroissante.
     */
    @EntityGraph(attributePaths = {"client", "vehicule", "vehicule.agence"})
    List<Reservation> findByClientIdClientAndVehiculeIdVehiculeAndDateFinBetweenOrderByDateFinDesc(
            Long idClient,
            Long idVehicule,
            LocalDate dateDebut,
            LocalDate dateFin
    );

    /**
     * Retourne les réservations CONFIRMEE dont la date de fin est
     * strictement inférieure à la date passée en paramètre
     * (utilisé pour clôturer les locations terminées).
     *
     * @param statut statut à filtrer (CONFIRMEE)
     * @param date   date de référence (aujourd'hui)
     */
    @Query("""
            SELECT r FROM Reservation r
            JOIN FETCH r.vehicule v
            WHERE r.statut = :statut
              AND r.dateFin < :date
            """)
    List<Reservation> findReservationsTerminees(@Param("statut") StatutReservation statut,
                                                @Param("date") LocalDate date);
}