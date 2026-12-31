
package tn.zynix.zynix.Service;

import tn.zynix.zynix.dto.ChiffreAffairesAgenceDTO;
import tn.zynix.zynix.entity.Agence;
import tn.zynix.zynix.repository.AgenceRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class AgenceService implements IAgenceService {

    private final AgenceRepository Ar;

    public AgenceService(AgenceRepository Ar) {
        this.Ar = Ar;
    }

    @Override
    public Agence addAgence(Agence agence) {
        return Ar.save(agence);
    }

    @Override
    public List<Agence> findAllAgences() {
        return Ar.findAll();
    }

    @Override
    public Agence findAgenceById(Long id) {
        return Ar.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Agence introuvable : " + id));
    }

    @Override
    public Agence updateAgence(Agence agence) {

        if (agence.getIdAgence() == null ||
                !Ar.existsById(agence.getIdAgence())) {
            throw new RuntimeException("Agence introuvable");
        }

        return Ar.save(agence);
    }

    @Override
    public void deleteAgence(Long id) {

        if (!Ar.existsById(id)) {
            throw new RuntimeException("Agence introuvable : " + id);
        }

        Ar.deleteById(id);
    }

    @Override
    public List<Agence> findAgencesAvecContratSuperieurA(BigDecimal montant) {
        return Ar.findDistinctByVehiculesReservationsContratMontantTotalGreaterThan(montant);
    }

    @Override
    public List<ChiffreAffairesAgenceDTO> getChiffreAffairesParAgence() {
        return Ar.findChiffreAffairesParAgence();
    }
}
