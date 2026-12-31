package tn.zynix.zynix;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import tn.zynix.zynix.entity.*;
import tn.zynix.zynix.entity.enums.CategorieVehicle;
import tn.zynix.zynix.entity.enums.StatutReservation;
import tn.zynix.zynix.entity.enums.StatutVehicle;
import tn.zynix.zynix.repository.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Component
@Profile("demo")
public class DemoDataSeeder implements CommandLineRunner {

    private final AgenceRepository agenceRepository;
    private final ClientRepository clientRepository;
    private final VehiculeRepository vehiculeRepository;
    private final ReservationRepository reservationRepository;
    private final ContratRepository contratRepository;

    public DemoDataSeeder(AgenceRepository agenceRepository,
                          ClientRepository clientRepository,
                          VehiculeRepository vehiculeRepository,
                          ReservationRepository reservationRepository,
                          ContratRepository contratRepository) {
        this.agenceRepository = agenceRepository;
        this.clientRepository = clientRepository;
        this.vehiculeRepository = vehiculeRepository;
        this.reservationRepository = reservationRepository;
        this.contratRepository = contratRepository;
    }

    @Override
    public void run(String... args) {
        LocalDate today = LocalDate.now();

        Agence tunis = new Agence();
        tunis.setNom("Zynix Tunis");
        tunis.setVille("Tunis");
        tunis.setAdresse("Ave Habib Bourguiba");
        tunis.setTelephone("71000001");
        tunis = agenceRepository.save(tunis);

        Agence sousse = new Agence();
        sousse.setNom("Zynix Sousse");
        sousse.setVille("Sousse");
        sousse.setAdresse("Boulevard Corniche");
        sousse.setTelephone("73000002");
        sousse = agenceRepository.save(sousse);

        Vehicule v1 = saveVehicule("123-TN-456", "Renault", "Clio", CategorieVehicle.CITADINE, "90.00", StatutVehicle.DISPONIBLE, tunis);
        Vehicule v2 = saveVehicule("124-TN-457", "Peugeot", "208", CategorieVehicle.CITADINE, "95.00", StatutVehicle.DISPONIBLE, tunis);
        Vehicule v4 = saveVehicule("200-TN-999", "BMW", "Serie 3", CategorieVehicle.BERLINE, "250.00", StatutVehicle.DISPONIBLE, sousse);

        Client c1 = saveClient("Ben Ali", "Sami", "sami@example.com");
        Client c2 = saveClient("Trabelsi", "Amira", "amira@example.com");
        Client c3 = saveClient("Gharbi", "Youssef", "youssef@example.com");
        Client c4 = saveClient("Mansouri", "Nour", "nour@example.com");
        Client c5 = saveClient("Jebali", "Karim", "karim@example.com");
        saveClient("Zero", "Client", "zero@example.com");

        Reservation r1 = saveReservation(c1, v1, today.minusDays(2), today.plusDays(1), StatutReservation.CONFIRMEE);
        saveContrat(r1, "500.00", true);

        Reservation r2 = saveReservation(c1, v1, today.plusDays(4), today.plusDays(8), StatutReservation.CONFIRMEE);
        saveContrat(r2, "1200.00", true);

        Reservation r3 = saveReservation(c1, v1, today.plusDays(9), today.plusDays(12), StatutReservation.CONFIRMEE);
        saveContrat(r3, "300.00", true);

        Reservation rS1 = saveReservation(c2, v4, today.minusDays(5), today.minusDays(2), StatutReservation.TERMINEE);
        saveContrat(rS1, "400.00", true);
        saveReservation(c2, v4, today.plusDays(20), today.plusDays(22), StatutReservation.CONFIRMEE);

        saveReservation(c3, v2, today.minusDays(10), today.minusDays(8), StatutReservation.TERMINEE);
        saveReservation(c3, v4, today.plusDays(30), today.plusDays(32), StatutReservation.CONFIRMEE);

        saveReservation(c4, v4, today.plusDays(35), today.plusDays(37), StatutReservation.CONFIRMEE);
        saveReservation(c5, v4, today.plusDays(40), today.plusDays(41), StatutReservation.CONFIRMEE);
    }

    private Vehicule saveVehicule(String immat, String marque, String modele, CategorieVehicle cat, String tarif, StatutVehicle statut, Agence agence) {
        Vehicule v = new Vehicule();
        v.setImmatriculation(immat);
        v.setMarque(marque);
        v.setModele(modele);
        v.setCategorie(cat);
        v.setTarifJournalier(new BigDecimal(tarif));
        v.setStatut(statut);
        v.setAgence(agence);
        return vehiculeRepository.save(v);
    }

    private Client saveClient(String nom, String prenom, String email) {
        Client c = new Client();
        c.setNom(nom);
        c.setPrenom(prenom);
        c.setEmail(email);
        c.setDateInscription(LocalDate.now());
        return clientRepository.save(c);
    }

    private Reservation saveReservation(Client c, Vehicule v, LocalDate d1, LocalDate d2, StatutReservation s) {
        Reservation r = new Reservation();
        r.setClient(c);
        r.setVehicule(v);
        r.setDateDebut(d1);
        r.setDateFin(d2);
        r.setStatut(s);
        return reservationRepository.save(r);
    }

    private Contrat saveContrat(Reservation r, String montant, boolean valide) {
        Contrat c = new Contrat();
        c.setReservation(r);
        c.setDateSignature(LocalDate.now());
        c.setMontantTotal(new BigDecimal(montant));
        c.setValide(valide);
        return contratRepository.save(c);
    }
}
