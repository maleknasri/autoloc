package tn.zynix.zynix.Service;

import tn.zynix.zynix.entity.Equipement;
import java.util.List;

public interface IEquipementService {

    Equipement addEquipement(Equipement equipement);

    List<Equipement> findAllEquipements();

    Equipement findEquipementById(Long id);

    Equipement updateEquipement(Equipement equipement);

    void deleteEquipement(Long id);
}