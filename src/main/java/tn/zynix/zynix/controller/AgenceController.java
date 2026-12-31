
package tn.zynix.zynix.controller;

import org.springframework.web.bind.annotation.*;
import tn.zynix.zynix.dto.ChiffreAffairesAgenceDTO;
import tn.zynix.zynix.entity.Agence;
import tn.zynix.zynix.Service.IAgenceService;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/agences")
public class AgenceController {

    private final IAgenceService agenceService;

    public AgenceController(IAgenceService agenceService) {
        this.agenceService = agenceService;
    }

    // Ajouter une agence
    @PostMapping("add")
    public Agence addAgence(@RequestBody Agence agence) {
        return agenceService.addAgence(agence);
    }

    // Afficher toutes les agences
    @GetMapping("read")
    public List<Agence> findAllAgences() {
        return agenceService.findAllAgences();
    }

    // Rechercher une agence par ID
    @GetMapping("find/{id}")
    public Agence findAgenceById(@PathVariable Long id) {
        return agenceService.findAgenceById(id);
    }

    // Modifier une agence
    @PutMapping("update")
    public Agence updateAgence(@RequestBody Agence agence) {
        return agenceService.updateAgence(agence);
    }

    // Supprimer une agence
    @DeleteMapping("delete/{id}")
    public void deleteAgence(@PathVariable Long id) {
        agenceService.deleteAgence(id);
    }

    // Requête keyword : agences ayant au moins un contrat avec montantTotal > montant
    @GetMapping("/contrat-superieur")
    public List<Agence> findAgencesAvecContratSuperieurA(@RequestParam BigDecimal montant) {
        return agenceService.findAgencesAvecContratSuperieurA(montant);
    }

    // Requête JPQL : chiffre d'affaires par agence
    @GetMapping("/chiffre-affaires")
    public List<ChiffreAffairesAgenceDTO> getChiffreAffairesParAgence() {
        return agenceService.getChiffreAffairesParAgence();
    }
}
