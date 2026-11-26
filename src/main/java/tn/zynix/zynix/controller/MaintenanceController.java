
package tn.zynix.zynix.controller;

import org.springframework.web.bind.annotation.*;
import tn.zynix.zynix.entity.Maintenance;
import tn.zynix.zynix.Service.IMaintenanceService;

import java.util.List;

@RestController
@RequestMapping("/maintenances")
public class MaintenanceController {

    private final IMaintenanceService maintenanceService;

    public MaintenanceController(IMaintenanceService maintenanceService) {
        this.maintenanceService = maintenanceService;
    }

    // Ajouter une maintenance
    @PostMapping("add")
    public Maintenance addMaintenance(@RequestBody Maintenance maintenance) {
        return maintenanceService.addMaintenance(maintenance);
    }

    // Afficher toutes les maintenances
    @GetMapping("getall")
    public List<Maintenance> getAllMaintenances() {
        return maintenanceService.getAllMaintenances();
    }

    // Rechercher une maintenance par ID
    @GetMapping("find/{id}")
    public Maintenance getMaintenanceById(@PathVariable Long id) {
        return maintenanceService.getMaintenanceById(id);
    }

    // Modifier une maintenance
    @PutMapping("update")
    public Maintenance updateMaintenance(@RequestBody Maintenance maintenance) {
        return maintenanceService.updateMaintenance(maintenance);
    }

    // Supprimer une maintenance
    @DeleteMapping("del/{id}")
    public void deleteMaintenance(@PathVariable Long id) {
        maintenanceService.deleteMaintenance(id);
    }

    // Rechercher des maintenances par mot-clé
    @GetMapping("/rechercher")
    public List<Maintenance> rechercher(@RequestParam String keyword) {
        return maintenanceService.rechercher(keyword);
    }
}
