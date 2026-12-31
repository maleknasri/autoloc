
package tn.zynix.zynix.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.zynix.zynix.entity.Vehicule;
import tn.zynix.zynix.entity.enums.CategorieVehicle;

import java.time.LocalDate;
import java.util.List;

public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    /**
     * Requête JPQL : véhicules disponibles pour une ville, une catégorie et une période données,
     * en excluant ceux ayant une réservation chevauchante.
     */
    @Query("""
            SELECT v FROM Vehicule v
            JOIN FETCH v.agence a
            WHERE LOWER(a.ville) = LOWER(:ville)
              AND v.categorie = :categorie
              AND v.statut = tn.zynix.zynix.entity.enums.StatutVehicle.DISPONIBLE
              AND NOT EXISTS (
                  SELECT r FROM Reservation r
                  WHERE r.vehicule = v
                    AND r.statut <> tn.zynix.zynix.entity.enums.StatutReservation.ANNULEE
                    AND r.statut <> tn.zynix.zynix.entity.enums.StatutReservation.TERMINEE
                    AND r.dateDebut <= :dateFin
                    AND r.dateFin >= :dateDebut
              )
            """)
    List<Vehicule> findVehiculesDisponibles(
            @Param("ville") String ville,
            @Param("categorie") CategorieVehicle categorie,
            @Param("dateDebut") LocalDate dateDebut,
            @Param("dateFin") LocalDate dateFin
    );
}




