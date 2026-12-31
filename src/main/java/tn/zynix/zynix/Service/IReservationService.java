package tn.zynix.zynix.Service;

import tn.zynix.zynix.entity.Reservation;
import java.time.LocalDate;
import java.util.List;

public interface IReservationService {

    Reservation addReservation(Reservation reservation);

    Reservation updateReservation(Reservation reservation);

    Reservation getReservationById(Long id);

    List<Reservation> getAllReservations();

    void deleteReservation(Long id);

    List<Reservation> rechercher(String keyword);

    List<Reservation> findReservationsClientVehiculeEntreDates(
            Long idClient,
            Long idVehicule,
            LocalDate dateDebut,
            LocalDate dateFin
    );
}