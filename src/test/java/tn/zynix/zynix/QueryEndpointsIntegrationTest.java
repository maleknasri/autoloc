package tn.zynix.zynix;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.WebApplicationContext;
import tn.zynix.zynix.entity.*;
import tn.zynix.zynix.entity.enums.CategorieVehicle;
import tn.zynix.zynix.entity.enums.StatutReservation;
import tn.zynix.zynix.entity.enums.StatutVehicle;
import tn.zynix.zynix.repository.*;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@Transactional
class QueryEndpointsIntegrationTest {

    @Autowired
    private WebApplicationContext webApplicationContext;

    @Autowired
    private AgenceRepository agenceRepository;

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private VehiculeRepository vehiculeRepository;

    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private ContratRepository contratRepository;

    private MockMvc mockMvc;

    private Client client1;
    private Vehicule v1Tunis;
    private LocalDate today;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
        today = LocalDate.now();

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

        v1Tunis = new Vehicule();
        v1Tunis.setImmatriculation("123-TN-456");
        v1Tunis.setMarque("Renault");
        v1Tunis.setModele("Clio");
        v1Tunis.setCategorie(CategorieVehicle.CITADINE);
        v1Tunis.setTarifJournalier(new BigDecimal("90.00"));
        v1Tunis.setStatut(StatutVehicle.DISPONIBLE);
        v1Tunis.setAgence(tunis);
        v1Tunis = vehiculeRepository.save(v1Tunis);

        Vehicule v2Tunis = new Vehicule();
        v2Tunis.setImmatriculation("124-TN-457");
        v2Tunis.setMarque("Peugeot");
        v2Tunis.setModele("208");
        v2Tunis.setCategorie(CategorieVehicle.CITADINE);
        v2Tunis.setTarifJournalier(new BigDecimal("95.00"));
        v2Tunis.setStatut(StatutVehicle.DISPONIBLE);
        v2Tunis.setAgence(tunis);
        v2Tunis = vehiculeRepository.save(v2Tunis);

        Vehicule v3TunisMaint = new Vehicule();
        v3TunisMaint.setImmatriculation("125-TN-458");
        v3TunisMaint.setMarque("Volkswagen");
        v3TunisMaint.setModele("Polo");
        v3TunisMaint.setCategorie(CategorieVehicle.CITADINE);
        v3TunisMaint.setTarifJournalier(new BigDecimal("100.00"));
        v3TunisMaint.setStatut(StatutVehicle.MAINTENANCE);
        v3TunisMaint.setAgence(tunis);
        vehiculeRepository.save(v3TunisMaint);

        Vehicule v4Sousse = new Vehicule();
        v4Sousse.setImmatriculation("200-TN-999");
        v4Sousse.setMarque("BMW");
        v4Sousse.setModele("Serie 3");
        v4Sousse.setCategorie(CategorieVehicle.BERLINE);
        v4Sousse.setTarifJournalier(new BigDecimal("250.00"));
        v4Sousse.setStatut(StatutVehicle.DISPONIBLE);
        v4Sousse.setAgence(sousse);
        v4Sousse = vehiculeRepository.save(v4Sousse);

        client1 = createClient("Ben Ali", "Sami", "sami@example.com");
        Client client2 = createClient("Trabelsi", "Amira", "amira@example.com");
        Client client3 = createClient("Gharbi", "Youssef", "youssef@example.com");
        Client client4 = createClient("Mansouri", "Nour", "nour@example.com");
        Client client5 = createClient("Jebali", "Karim", "karim@example.com");
        createClient("Zero", "Client", "zero@example.com");

        // Client 1: 4 réservations sur v1Tunis (avec 3 contrats)
        Reservation r1 = createReservation(client1, v1Tunis, today.minusDays(2), today.plusDays(1), StatutReservation.CONFIRMEE);
        createContrat(r1, new BigDecimal("500.00"), true);

        Reservation r2 = createReservation(client1, v1Tunis, today.plusDays(4), today.plusDays(8), StatutReservation.CONFIRMEE);
        createContrat(r2, new BigDecimal("1200.00"), true);

        Reservation r3 = createReservation(client1, v1Tunis, today.plusDays(9), today.plusDays(12), StatutReservation.CONFIRMEE);
        createContrat(r3, new BigDecimal("300.00"), true);

        createReservation(client1, v1Tunis, today.plusDays(15), today.plusDays(20), StatutReservation.ANNULEE);

        // Client 2: 3 réservations sur v4Sousse
        Reservation rS1 = createReservation(client2, v4Sousse, today.minusDays(5), today.minusDays(2), StatutReservation.TERMINEE);
        createContrat(rS1, new BigDecimal("400.00"), true);
        createReservation(client2, v4Sousse, today.plusDays(20), today.plusDays(22), StatutReservation.CONFIRMEE);
        createReservation(client2, v4Sousse, today.plusDays(25), today.plusDays(27), StatutReservation.EN_ATTENTE);

        // Client 3: 2 réservations
        createReservation(client3, v2Tunis, today.minusDays(10), today.minusDays(8), StatutReservation.TERMINEE);
        createReservation(client3, v4Sousse, today.plusDays(30), today.plusDays(32), StatutReservation.CONFIRMEE);

        // Client 4: 1 réservation
        createReservation(client4, v4Sousse, today.plusDays(35), today.plusDays(37), StatutReservation.CONFIRMEE);

        // Client 5: 1 réservation
        createReservation(client5, v4Sousse, today.plusDays(40), today.plusDays(41), StatutReservation.CONFIRMEE);
    }

    private Client createClient(String nom, String prenom, String email) {
        Client c = new Client();
        c.setNom(nom);
        c.setPrenom(prenom);
        c.setEmail(email);
        c.setDateInscription(LocalDate.now());
        return clientRepository.save(c);
    }

    private Reservation createReservation(Client client, Vehicule vehicule, LocalDate debut, LocalDate fin, StatutReservation statut) {
        Reservation r = new Reservation();
        r.setClient(client);
        r.setVehicule(vehicule);
        r.setDateDebut(debut);
        r.setDateFin(fin);
        r.setStatut(statut);
        return reservationRepository.save(r);
    }

    private Contrat createContrat(Reservation reservation, BigDecimal montant, boolean valide) {
        Contrat c = new Contrat();
        c.setReservation(reservation);
        c.setDateSignature(LocalDate.now());
        c.setMontantTotal(montant);
        c.setValide(valide);
        return contratRepository.save(c);
    }

    @Test
    void testKeyword_ContratsByClientNomAndPrenom() throws Exception {
        mockMvc.perform(get("/contrats/client")
                        .param("nom", "Ben Ali")
                        .param("prenom", "Sami"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(3)));
    }

    @Test
    void testKeyword_ReservationsClientVehiculeEntreDatesOrderDesc() throws Exception {
        mockMvc.perform(get("/reservations/client-vehicule")
                        .param("idClient", client1.getIdClient().toString())
                        .param("idVehicule", v1Tunis.getIdVehicule().toString())
                        .param("dateDebut", today.toString())
                        .param("dateFin", today.plusDays(15).toString()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(3)))
                .andExpect(jsonPath("$[0].dateFin").value(today.plusDays(12).toString()))
                .andExpect(jsonPath("$[1].dateFin").value(today.plusDays(8).toString()))
                .andExpect(jsonPath("$[2].dateFin").value(today.plusDays(1).toString()));
    }

    @Test
    void testKeyword_AgencesContratSuperieurA() throws Exception {
        mockMvc.perform(get("/agences/contrat-superieur")
                        .param("montant", "1000"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].nom").value("Zynix Tunis"));
    }

    @Test
    void testJpql_VehiculesDisponiblesSansChevauchement() throws Exception {
        // v1Tunis est réservé du today+4 au today+8, v3TunisMaint est en MAINTENANCE -> seul v2Tunis (Peugeot 208) doit être disponible
        mockMvc.perform(get("/vehicules/disponibles")
                        .param("ville", "Tunis")
                        .param("categorie", "CITADINE")
                        .param("dateDebut", today.plusDays(5).toString())
                        .param("dateFin", today.plusDays(7).toString()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].immatriculation").value("124-TN-457"));
    }

    @Test
    void testJpql_ChiffreAffairesParAgence() throws Exception {
        mockMvc.perform(get("/agences/chiffre-affaires"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].nomAgence").value("Zynix Tunis"))
                .andExpect(jsonPath("$[0].chiffreAffaires").value(2000.00))
                .andExpect(jsonPath("$[1].nomAgence").value("Zynix Sousse"))
                .andExpect(jsonPath("$[1].chiffreAffaires").value(400.00));
    }

    @Test
    void testJpql_ContratsExpirantSousNHeures() throws Exception {
        mockMvc.perform(get("/contrats/expirant")
                        .param("heures", "48"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].montantTotal").value(500.00));
    }

    @Test
    void testJpql_Top5Clients() throws Exception {
        mockMvc.perform(get("/clients/top5"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(5)))
                .andExpect(jsonPath("$[0].nom").value("Ben Ali"))
                .andExpect(jsonPath("$[0].nombreReservations").value(4))
                .andExpect(jsonPath("$[1].nom").value("Trabelsi"))
                .andExpect(jsonPath("$[1].nombreReservations").value(3));
    }
}
