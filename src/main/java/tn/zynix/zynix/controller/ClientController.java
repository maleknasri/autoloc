
package tn.zynix.zynix.controller;

import org.springframework.web.bind.annotation.*;
import tn.zynix.zynix.dto.TopClientDTO;
import tn.zynix.zynix.entity.Client;
import tn.zynix.zynix.Service.IClientService;

import java.util.List;

@RestController
@RequestMapping("/clients")
public class ClientController {

    private final IClientService clientService;

    public ClientController(IClientService clientService) {
        this.clientService = clientService;
    }

    // Ajouter un client
    @PostMapping("ajouter")
    public Client addClient(@RequestBody Client client) {
        return clientService.addClient(client);
    }

    // Afficher tous les clients
    @GetMapping("read")
    public List<Client> findAllClients() {
        return clientService.findAllClients();
    }

    // Rechercher un client par ID
    @GetMapping("find/{id}")
    public Client findClientById(@PathVariable Long id) {
        return clientService.findClientById(id);
    }

    // Modifier un client
    @PutMapping("update")
    public Client updateClient(@RequestBody Client client) {
        return clientService.updateClient(client);
    }

    // Supprimer un client
    @DeleteMapping("delete/{id}")
    public void deleteClient(@PathVariable Long id) {
        clientService.deleteClient(id);
    }

    // Requête JPQL : top 5 des clients par nombre de réservations
    @GetMapping("/top5")
    public List<TopClientDTO> findTop5Clients() {
        return clientService.findTop5Clients();
    }
}
