package tn.zynix.zynix.Service;

import tn.zynix.zynix.entity.Reservation;
import tn.zynix.zynix.repository.ReservationRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ReservationService implements IReservationService {

    private final ReservationRepository reservationRepository;

    public ReservationService(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    @Override
    public Reservation addReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation updateReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation getReservationById(Long id) {
        return reservationRepository.findById(id)
                .orElse(null);
    }

    @Override
    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }

    @Override
    public void deleteReservation(Long id) {
        reservationRepository.deleteById(id);
    }

    @Override
    public List<Reservation> rechercher(String keyword) {
        return reservationRepository.findAll();
    }

    @Override
    public List<Reservation> findReservationsClientVehiculeEntreDates(
            Long idClient,
            Long idVehicule,
            LocalDate dateDebut,
            LocalDate dateFin) {
        return reservationRepository.findByClientIdClientAndVehiculeIdVehiculeAndDateFinBetweenOrderByDateFinDesc(
                idClient, idVehicule, dateDebut, dateFin);
    }
}