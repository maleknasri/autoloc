
package tn.zynix.zynix.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.zynix.zynix.dto.ChiffreAffairesAgenceDTO;
import tn.zynix.zynix.entity.Agence;

import java.math.BigDecimal;
import java.util.List;

public interface AgenceRepository extends JpaRepository<Agence, Long> {

    /**
     * Requête keyword : liste des agences qui ont au moins un contrat
     * dont le montant total est supérieur au montant passé en paramètre.
     */
    List<Agence> findDistinctByVehiculesReservationsContratMontantTotalGreaterThan(BigDecimal montant);

    /**
     * Requête JPQL : chiffre d'affaires (somme des montants de contrats) par agence.
     */
    @Query("""
            SELECT new tn.zynix.zynix.dto.ChiffreAffairesAgenceDTO(
                a.idAgence,
                a.nom,
                a.ville,
                SUM(c.montantTotal)
            )
            FROM Agence a
            LEFT JOIN a.vehicules v
            LEFT JOIN v.reservations r
            LEFT JOIN r.contrat c
            GROUP BY a.idAgence, a.nom, a.ville
            ORDER BY SUM(c.montantTotal) DESC
            """)
    List<ChiffreAffairesAgenceDTO> findChiffreAffairesParAgence();
}
