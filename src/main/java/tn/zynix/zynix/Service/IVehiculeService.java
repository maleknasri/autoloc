package tn.zynix.zynix.Service;

import tn.zynix.zynix.entity.Vehicule;
import tn.zynix.zynix.entity.enums.CategorieVehicle;
import java.time.LocalDate;
import java.util.List;

public interface IVehiculeService {

    Vehicule addVehicule(Vehicule vehicule);

    List<Vehicule> findAllVehicules();

    Vehicule findVehiculeById(Long id);

    Vehicule updateVehicule(Vehicule vehicule);

    void deleteVehicule(Long id);
    Vehicule affecterVehicule(Long idVehicule, Long idAgence);
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);

    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);

    List<Vehicule> findVehiculesDisponibles(
            String ville,
            CategorieVehicle categorie,
            LocalDate dateDebut,
            LocalDate dateFin
    );
}