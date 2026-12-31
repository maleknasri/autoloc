
package tn.zynix.zynix.controller;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.zynix.zynix.entity.Reservation;
import tn.zynix.zynix.Service.IReservationService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/reservations")
public class ReservationController {

    private final IReservationService reservationService;

    public ReservationController(IReservationService reservationService) {
        this.reservationService = reservationService;
    }

    // Ajouter une réservation
    @PostMapping("add")
    public Reservation addReservation(@RequestBody Reservation reservation) {
        return reservationService.addReservation(reservation);
    }

    // Afficher toutes les réservations
    @GetMapping("getall")
    public List<Reservation> getAllReservations() {
        return reservationService.getAllReservations();
    }

    // Rechercher une réservation par ID
    @GetMapping("find/{id}")
    public Reservation getReservationById(@PathVariable Long id) {
        return reservationService.getReservationById(id);
    }

    // Modifier une réservation
    @PutMapping("update")
    public Reservation updateReservation(@RequestBody Reservation reservation) {
        return reservationService.updateReservation(reservation);
    }

    // Supprimer une réservation
    @DeleteMapping("del/{id}")
    public void deleteReservation(@PathVariable Long id) {
        reservationService.deleteReservation(id);
    }

    // Rechercher des réservations par mot-clé
    @GetMapping("/rechercher")
    public List<Reservation> rechercher(@RequestParam String keyword) {
        return reservationService.rechercher(keyword);
    }

    // Requête keyword : réservations d'un client pour un véhicule dont dateFin est entre deux dates, triées DESC
    @GetMapping("/client-vehicule")
    public List<Reservation> findReservationsClientVehiculeEntreDates(
            @RequestParam Long idClient,
            @RequestParam Long idVehicule,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateDebut,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateFin) {
        return reservationService.findReservationsClientVehiculeEntreDates(idClient, idVehicule, dateDebut, dateFin);
    }
}
