
package tn.zynix.zynix.Service;

import tn.zynix.zynix.entity.Equipement;
import tn.zynix.zynix.repository.EquipementRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EquipmentService implements IEquipementService {

    private final EquipementRepository equipementRepository;

    public EquipmentService(EquipementRepository equipementRepository) {
        this.equipementRepository = equipementRepository;
    }

    @Override
    public Equipement addEquipement(Equipement equipement) {
        return equipementRepository.save(equipement);
    }

    @Override
    public List<Equipement> findAllEquipements() {
        return equipementRepository.findAll();
    }

    @Override
    public Equipement findEquipementById(Long id) {
        return equipementRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Équipement introuvable : " + id));
    }

    @Override
    public Equipement updateEquipement(Equipement equipement) {
        if (equipement.getIdEquipement() == null ||
                !equipementRepository.existsById(equipement.getIdEquipement())) {
            throw new RuntimeException("Équipement introuvable");
        }

        return equipementRepository.save(equipement);
    }

    @Override
    public void deleteEquipement(Long id) {
        if (!equipementRepository.existsById(id)) {
            throw new RuntimeException("Équipement introuvable : " + id);
        }

        equipementRepository.deleteById(id);
    }
}
