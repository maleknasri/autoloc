
package tn.zynix.zynix.repository;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.zynix.zynix.dto.TopClientDTO;
import tn.zynix.zynix.entity.Client;

import java.util.List;

public interface ClientRepository extends JpaRepository<Client, Long> {

    /**
     * Requête JPQL : top N (5) des clients par nombre de réservations.
     */
    @Query("""
            SELECT new tn.zynix.zynix.dto.TopClientDTO(
                c.idClient,
                c.nom,
                c.prenom,
                c.email,
                COUNT(r)
            )
            FROM Client c
            LEFT JOIN c.reservations r
            GROUP BY c.idClient, c.nom, c.prenom, c.email
            ORDER BY COUNT(r) DESC
            """)
    List<TopClientDTO> findTopClientsByReservations(Pageable pageable);
}
