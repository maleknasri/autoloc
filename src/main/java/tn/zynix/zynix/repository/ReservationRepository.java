package tn.zynix.zynix.repository;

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
     * Retourne les réservations CONFIRMEE dont la date de fin est
     * strictement inférieure ou égale à la date passée en paramètre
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