
package tn.zynix.zynix.controller;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.zynix.zynix.entity.Vehicule;
import tn.zynix.zynix.entity.enums.CategorieVehicle;
import tn.zynix.zynix.Service.IVehiculeService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/vehicules")
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    public VehiculeController(IVehiculeService vehiculeService) {
        this.vehiculeService = vehiculeService;
    }

    // Ajouter un véhicule
    @PostMapping("add")
    public Vehicule addVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.addVehicule(vehicule);
    }

    // Afficher tous les véhicules
    @GetMapping("getall")
    public List<Vehicule> findAllVehicules() {
        return vehiculeService.findAllVehicules();
    }

    // Rechercher un véhicule par ID
    @GetMapping("find/{id}")
    public Vehicule findVehiculeById(@PathVariable Long id) {
        return vehiculeService.findVehiculeById(id);
    }

    // Modifier un véhicule
    @PutMapping("update")
    public Vehicule updateVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.updateVehicule(vehicule);
    }

    // Supprimer un véhicule
    @DeleteMapping("del/{id}")
    public void deleteVehicule(@PathVariable Long id) {
        vehiculeService.deleteVehicule(id);
    }

    @PutMapping("/affecter/{idVehicule}/{idAgence}")
    public Vehicule affecterVehicule(
            @PathVariable Long idVehicule,
            @PathVariable Long idAgence) {

        return vehiculeService.affecterVehicule(idVehicule, idAgence);
    }

    @PutMapping("/affecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule affecterEquipement(
            @PathVariable Long idVehicule,
            @PathVariable Long idEquipement) {

        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    @PutMapping("/desaffecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule desaffecterEquipement(
            @PathVariable Long idVehicule,
            @PathVariable Long idEquipement) {

        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }

    // Requête JPQL : véhicules disponibles pour une ville, catégorie et période (sans réservation chevauchante)
    @GetMapping("/disponibles")
    public List<Vehicule> findVehiculesDisponibles(
            @RequestParam String ville,
            @RequestParam CategorieVehicle categorie,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateDebut,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateFin) {
        return vehiculeService.findVehiculesDisponibles(ville, categorie, dateDebut, dateFin);
    }
}
