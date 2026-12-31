package tn.zynix.zynix.repository;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.zynix.zynix.entity.Contrat;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface ContratRepository extends JpaRepository<Contrat, Long> {

    /**
     * Requête keyword : récupère la liste des contrats d'un client par son nom et son prénom.
     */
    @EntityGraph(attributePaths = {"reservation", "reservation.client", "reservation.vehicule", "reservation.vehicule.agence"})
    List<Contrat> findByReservationClientNomAndReservationClientPrenom(String nom, String prenom);

    /**
     * Retourne les contrats dont la date de fin de réservation se situe
     * entre maintenant et la date limite (bornes incluses).
     *
     * @param now   date de référence (aujourd'hui)
     * @param limit date limite
     */
    @Query("""
            SELECT c FROM Contrat c
            JOIN FETCH c.reservation r
            JOIN FETCH r.vehicule v
            JOIN FETCH v.agence a
            JOIN FETCH r.client cl
            WHERE r.dateFin >= :now
              AND r.dateFin <= :limit
              AND r.statut <> tn.zynix.zynix.entity.enums.StatutReservation.TERMINEE
              AND r.statut <> tn.zynix.zynix.entity.enums.StatutReservation.ANNULEE
            """)
    List<Contrat> findContratsExpirantAvant(@Param("now") LocalDate now,
                                            @Param("limit") LocalDate limit);

    /**
     * Retourne les contrats arrivant à échéance sous N heures.
     */
    default List<Contrat> findContratsExpirantSousNHeures(int heures) {
        LocalDate now = LocalDate.now();
        LocalDate limit = LocalDateTime.now().plusHours(heures).toLocalDate();
        return findContratsExpirantAvant(now, limit);
    }
}
