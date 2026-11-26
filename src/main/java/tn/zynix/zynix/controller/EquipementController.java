
package tn.zynix.zynix.controller;

import org.springframework.web.bind.annotation.*;
import tn.zynix.zynix.entity.Equipement;
import tn.zynix.zynix.Service.IEquipementService;

import java.util.List;

@RestController
@RequestMapping("/equipements")
public class EquipementController {

    private final IEquipementService equipementService;

    public EquipementController(IEquipementService equipementService) {
        this.equipementService = equipementService;
    }

    // Ajouter un équipement
    @PostMapping("add")
    public Equipement addEquipement(@RequestBody Equipement equipement) {
        return equipementService.addEquipement(equipement);
    }

    // Afficher tous les équipements
    @GetMapping("read")
    public List<Equipement> findAllEquipements() {
        return equipementService.findAllEquipements();
    }

    // Rechercher un équipement par ID
    @GetMapping("find/{id}")
    public Equipement findEquipementById(@PathVariable Long id) {
        return equipementService.findEquipementById(id);
    }

    // Modifier un équipement
    @PutMapping("update")
    public Equipement updateEquipement(@RequestBody Equipement equipement) {
        return equipementService.updateEquipement(equipement);
    }

    // Supprimer un équipement
    @DeleteMapping("del/{id}")
    public void deleteEquipement(@PathVariable Long id) {
        equipementService.deleteEquipement(id);
    }
}
