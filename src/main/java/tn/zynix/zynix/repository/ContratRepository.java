package tn.zynix.zynix.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.zynix.zynix.entity.Contrat;

import java.time.LocalDate;
import java.util.List;

public interface ContratRepository extends JpaRepository<Contrat, Long> {

    /**
     * Retourne les contrats dont la date de fin de réservation se situe
     * entre maintenant et les prochaines 48 heures (bornes incluses).
     *
     * @param now   date de référence (aujourd'hui)
     * @param limit date limite (aujourd'hui + 2 jours)
     */
    @Query("""
            SELECT c FROM Contrat c
            JOIN FETCH c.reservation r
            JOIN FETCH r.vehicule v
            JOIN FETCH r.client cl
            WHERE r.dateFin >= :now
              AND r.dateFin <= :limit
              AND r.statut <> tn.zynix.zynix.entity.enums.StatutReservation.TERMINEE
              AND r.statut <> tn.zynix.zynix.entity.enums.StatutReservation.ANNULEE
            """)
    List<Contrat> findContratsExpirantAvant(@Param("now") LocalDate now,
                                            @Param("limit") LocalDate limit);
}
