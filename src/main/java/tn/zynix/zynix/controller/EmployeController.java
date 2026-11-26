
package tn.zynix.zynix.controller;

import org.springframework.web.bind.annotation.*;

import tn.zynix.zynix.Service.IEmployeService;
import tn.zynix.zynix.employe.EmployeRequestDTO;
import tn.zynix.zynix.employe.EmployeResponseDTO;

import java.util.List;

@RestController
@RequestMapping("/employes")
public class EmployeController {

    private final IEmployeService employeService;

    public EmployeController(IEmployeService employeService) {
        this.employeService = employeService;
    }

    // Ajouter un employé
    @PostMapping("/add")
    public EmployeResponseDTO addEmploye(
            @RequestBody EmployeRequestDTO dto) {

        return employeService.addEmploye(dto);
    }

    // Afficher tous les employés
    @GetMapping("/read")
    public List<EmployeResponseDTO> findAllEmployes() {
        return employeService.findAllEmployes();
    }

    // Rechercher un employé par ID
    @GetMapping("/find/{id}")
    public EmployeResponseDTO findEmployeById(
            @PathVariable Long id) {

        return employeService.findEmployeById(id);
    }

    // Modifier un employé
    @PutMapping("/update/{id}")
    public EmployeResponseDTO updateEmploye(
            @PathVariable Long id,
            @RequestBody EmployeRequestDTO dto) {

        return employeService.updateEmploye(id, dto);
    }

    // Supprimer un employé
    @DeleteMapping("/{id}")
    public void deleteEmploye(@PathVariable Long id) {
        employeService.deleteEmploye(id);
    }

    // Désaffecter un employé
    @PutMapping("/desaffecter/{idEmploye}")
    public EmployeResponseDTO desaffecterEmploye(
            @PathVariable Long idEmploye) {

        return employeService.desaffecterEmploye(idEmploye);
    }

    // Affecter un employé
    @PutMapping("/affecter/{idEmploye}/{idAgence}")
    public EmployeResponseDTO affecterEmploye(
            @PathVariable Long idEmploye,
            @PathVariable Long idAgence) {

        return employeService.affecterEmploye(idEmploye, idAgence);
    }
}
