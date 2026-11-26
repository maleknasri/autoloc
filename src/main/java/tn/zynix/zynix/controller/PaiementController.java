
package tn.zynix.zynix.controller;

import org.springframework.web.bind.annotation.*;
import tn.zynix.zynix.entity.Paiement;
import tn.zynix.zynix.Service.IPaiementService;

import java.util.List;

@RestController
@RequestMapping("/paiements")
public class PaiementController {

    private final IPaiementService paiementService;

    public PaiementController(IPaiementService paiementService) {
        this.paiementService = paiementService;
    }

    // Ajouter un paiement
    @PostMapping("add")
    public Paiement addPaiement(@RequestBody Paiement paiement) {
        return paiementService.addPaiement(paiement);
    }

    // Afficher tous les paiements
    @GetMapping("getall")
    public List<Paiement> getAllPaiements() {
        return paiementService.getAllPaiements();
    }

    // Rechercher un paiement par ID
    @GetMapping("find/{id}")
    public Paiement getPaiementById(@PathVariable Long id) {
        return paiementService.getPaiementById(id);
    }

    // Modifier un paiement
    @PutMapping("update")
    public Paiement updatePaiement(@RequestBody Paiement paiement) {
        return paiementService.updatePaiement(paiement);
    }

    // Supprimer un paiement
    @DeleteMapping("del/{id}")
    public void deletePaiement(@PathVariable Long id) {
        paiementService.deletePaiement(id);
    }

    // Rechercher des paiements par mot-clé
    @GetMapping("/rechercher")
    public List<Paiement> rechercher(@RequestParam String keyword) {
        return paiementService.rechercher(keyword);
    }
}
