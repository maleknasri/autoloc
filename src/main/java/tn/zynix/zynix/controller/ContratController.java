
package tn.zynix.zynix.controller;

import org.springframework.web.bind.annotation.*;
import tn.zynix.zynix.entity.Contrat;
import tn.zynix.zynix.Service.IContratService;

import java.util.List;

@RestController
@RequestMapping("/contrats")
public class ContratController {

    private final IContratService contratService;

    public ContratController(IContratService contratService) {
        this.contratService = contratService;
    }

    // Ajouter un contrat
    @PostMapping("add")
    public Contrat addContrat(@RequestBody Contrat contrat) {
        return contratService.addContrat(contrat);
    }

    // Afficher tous les contrats
    @GetMapping("read")
    public List<Contrat> findAllContrats() {
        return contratService.findAllContrats();
    }

    // Rechercher un contrat par ID
    @GetMapping("find/{id}")
    public Contrat findContratById(@PathVariable Long id) {
        return contratService.findContratById(id);
    }

    // Modifier un contrat
    @PutMapping("update")
    public Contrat updateContrat(@RequestBody Contrat contrat) {
        return contratService.updateContrat(contrat);
    }

    // Supprimer un contrat
    @DeleteMapping("delete/{id}")
    public void deleteContrat(@PathVariable Long id) {
        contratService.deleteContrat(id);
    }

    // Requête keyword : contrats d'un client par nom et prénom
    @GetMapping("/client")
    public List<Contrat> findContratsByClientNomAndPrenom(
            @RequestParam String nom,
            @RequestParam String prenom) {
        return contratService.findContratsByClientNomAndPrenom(nom, prenom);
    }

    // Requête JPQL : contrats arrivant à échéance sous N heures
    @GetMapping("/expirant")
    public List<Contrat> findContratsExpirantSousNHeures(
            @RequestParam(defaultValue = "48") int heures) {
        return contratService.findContratsExpirantSousNHeures(heures);
    }
}
