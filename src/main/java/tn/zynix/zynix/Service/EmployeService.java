
package tn.zynix.zynix.Service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import tn.zynix.zynix.employe.EmployeRequestDTO;
import tn.zynix.zynix.employe.EmployeResponseDTO;
import tn.zynix.zynix.entity.Agence;
import tn.zynix.zynix.entity.Employe;
import tn.zynix.zynix.mapper.EmployeMapper;
import tn.zynix.zynix.repository.AgenceRepository;
import tn.zynix.zynix.repository.EmployeRepositrory;

import java.util.List;

@Service
public class EmployeService implements IEmployeService {

    private final EmployeRepositrory employeRepository;
    private final AgenceRepository agenceRepository;
    private final EmployeMapper employeMapper;

    public EmployeService(
            EmployeRepositrory employeRepository,
            AgenceRepository agenceRepository,
            EmployeMapper employeMapper) {

        this.employeRepository = employeRepository;
        this.agenceRepository = agenceRepository;
        this.employeMapper = employeMapper;
    }

    // Ajouter un employé
    @Override
    @Transactional
    public EmployeResponseDTO addEmploye(EmployeRequestDTO dto) {

        Employe employe = employeMapper.toEntity(dto);

        if (dto.getIdAgence() != null) {
            Agence agence = agenceRepository.findById(dto.getIdAgence())
                    .orElseThrow(() ->
                            new RuntimeException("Agence introuvable"));

            employe.setAgence(agence);
        }

        Employe saved = employeRepository.save(employe);

        return employeMapper.toResponseDTO(saved);
    }

    // Afficher tous les employés
    @Override
    public List<EmployeResponseDTO> findAllEmployes() {

        return employeRepository.findAll()
                .stream()
                .map(employeMapper::toResponseDTO)
                .toList();
    }

    // Rechercher un employé par ID
    @Override
    public EmployeResponseDTO findEmployeById(Long id) {

        Employe employe = findEmployeEntityById(id);

        return employeMapper.toResponseDTO(employe);
    }

    // Méthode privée pour récupérer une entité
    private Employe findEmployeEntityById(Long id) {
        return employeRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Employé introuvable : " + id));
    }

    // Modifier un employé
    @Override
    @Transactional
    public EmployeResponseDTO updateEmploye(
            Long id, EmployeRequestDTO dto) {

        Employe employe = findEmployeEntityById(id);

        // Mapper les champs simples
        Employe updated = employeMapper.toEntity(dto);

        employe.setNom(updated.getNom());
        employe.setPrenom(updated.getPrenom());
        employe.setRole(updated.getRole());

        // Mettre à jour l'agence
        if (dto.getIdAgence() != null) {
            Agence agence = agenceRepository.findById(dto.getIdAgence())
                    .orElseThrow(() ->
                            new RuntimeException("Agence introuvable"));

            employe.setAgence(agence);
        } else {
            employe.setAgence(null);
        }

        Employe saved = employeRepository.save(employe);

        return employeMapper.toResponseDTO(saved);
    }

    // Supprimer un employé
    @Override
    public void deleteEmploye(Long id) {

        if (!employeRepository.existsById(id)) {
            throw new RuntimeException("Employé introuvable : " + id);
        }

        employeRepository.deleteById(id);
    }

    // Désaffecter un employé
    @Override
    @Transactional
    public EmployeResponseDTO desaffecterEmploye(Long idEmploye) {

        Employe employe = findEmployeEntityById(idEmploye);

        if (employe.getAgence() == null) {
            throw new RuntimeException("Employé déjà désaffecté");
        }

        employe.setAgence(null);

        Employe saved = employeRepository.save(employe);

        return employeMapper.toResponseDTO(saved);
    }

    // Affecter un employé
    @Override
    @Transactional
    public EmployeResponseDTO affecterEmploye(
            Long idEmploye, Long idAgence) {

        Employe employe = findEmployeEntityById(idEmploye);

        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() ->
                        new RuntimeException("Agence introuvable"));

        if (employe.getAgence() != null) {
            throw new RuntimeException(
                    "L'employé doit d'abord être désaffecté");
        }

        employe.setAgence(agence);

        Employe saved = employeRepository.save(employe);

        return employeMapper.toResponseDTO(saved);
    }
}
