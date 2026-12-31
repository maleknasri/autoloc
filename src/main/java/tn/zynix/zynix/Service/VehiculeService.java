package tn.zynix.zynix.Service;

import tn.zynix.zynix.entity.Vehicule;
import tn.zynix.zynix.repository.VehiculeRepository;
import org.springframework.stereotype.Service;
import tn.zynix.zynix.entity.Agence;
import tn.zynix.zynix.repository.AgenceRepository;
import org.springframework.transaction.annotation.Transactional;
import tn.zynix.zynix.repository.EquipementRepository;
import tn.zynix.zynix.entity.Equipement;
import tn.zynix.zynix.entity.enums.CategorieVehicle;

import java.time.LocalDate;
import java.util.List;

@Service
public class VehiculeService implements IVehiculeService {

    private final VehiculeRepository vehiculeRepository;
    private final AgenceRepository agenceRepository;
    private final EquipementRepository equipementRepository;
    public VehiculeService(
            VehiculeRepository vehiculeRepository,
            AgenceRepository agenceRepository,
            EquipementRepository equipementRepository) {

        this.vehiculeRepository = vehiculeRepository;
        this.agenceRepository = agenceRepository;
        this.equipementRepository = equipementRepository;
    }

    @Override
    public Vehicule addVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public List<Vehicule> findAllVehicules() {
        return vehiculeRepository.findAll();
    }

    @Override
    public Vehicule findVehiculeById(Long id) {
        return vehiculeRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Véhicule introuvable : " + id));
    }

    @Override
    public Vehicule updateVehicule(Vehicule vehicule) {
        if (vehicule.getIdVehicule() == null ||
                !vehiculeRepository.existsById(vehicule.getIdVehicule())) {
            throw new RuntimeException("Véhicule introuvable");
        }

        return vehiculeRepository.save(vehicule);
    }

    @Override
    public void deleteVehicule(Long id) {
        if (!vehiculeRepository.existsById(id)) {
            throw new RuntimeException("Véhicule introuvable : " + id);
        }

        vehiculeRepository.deleteById(id);
    }
    @Override
    @Transactional
    public Vehicule affecterVehicule(Long idVehicule, Long idAgence) {

        Vehicule v = findVehiculeById(idVehicule);

        Agence a = agenceRepository.findById(idAgence)
                .orElseThrow(() ->
                        new RuntimeException("Agence introuvable : " + idAgence));

        if (v.getAgence() != null) {
            throw new RuntimeException(
                    "Ce véhicule est déjà affecté à une agence");
        }

        v.setAgence(a);

        return vehiculeRepository.save(v);
    }

    @Override
    @Transactional
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {

        Vehicule v = findVehiculeById(idVehicule);

        Equipement e = equipementRepository.findById(idEquipement)
                .orElseThrow(() ->
                        new RuntimeException("Equipement introuvable"));

        if (v.getEquipements().contains(e)) {
            throw new RuntimeException("Equipement déjà affecté");
        }

        v.getEquipements().add(e);

        return vehiculeRepository.save(v);
    }

    @Override
    @Transactional
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement) {

        Vehicule v = findVehiculeById(idVehicule);

        Equipement e = equipementRepository.findById(idEquipement)
                .orElseThrow(() ->
                        new RuntimeException("Equipement introuvable"));

        if (!v.getEquipements().contains(e)) {
            throw new RuntimeException("Equipement non affecté à ce véhicule");
        }

        v.getEquipements().remove(e);

        return vehiculeRepository.save(v);
    }

    @Override
    public List<Vehicule> findVehiculesDisponibles(
            String ville,
            CategorieVehicle categorie,
            LocalDate dateDebut,
            LocalDate dateFin) {
        return vehiculeRepository.findVehiculesDisponibles(ville, categorie, dateDebut, dateFin);
    }
}