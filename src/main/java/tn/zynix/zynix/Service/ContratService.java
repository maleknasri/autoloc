package tn.zynix.zynix.Service;

import tn.zynix.zynix.entity.Contrat;
import tn.zynix.zynix.repository.ContratRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContratService implements IContratService {

    private final ContratRepository contratRepository;

    public ContratService(ContratRepository contratRepository) {
        this.contratRepository = contratRepository;
    }

    @Override
    public Contrat addContrat(Contrat contrat) {
        return contratRepository.save(contrat);
    }

    @Override
    public List<Contrat> findAllContrats() {
        return contratRepository.findAll();
    }

    @Override
    public Contrat findContratById(Long id) {
        return contratRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Contrat introuvable : " + id));
    }

    @Override
    public Contrat updateContrat(Contrat contrat) {
        if (contrat.getIdContrat() == null ||
                !contratRepository.existsById(contrat.getIdContrat())) {
            throw new RuntimeException("Contrat introuvable");
        }

        return contratRepository.save(contrat);
    }

    @Override
    public void deleteContrat(Long id) {
        if (!contratRepository.existsById(id)) {
            throw new RuntimeException("Contrat introuvable : " + id);
        }

        contratRepository.deleteById(id);
    }

    @Override
    public List<Contrat> findContratsByClientNomAndPrenom(String nom, String prenom) {
        return contratRepository.findByReservationClientNomAndReservationClientPrenom(nom, prenom);
    }

    @Override
    public List<Contrat> findContratsExpirantSousNHeures(int heures) {
        return contratRepository.findContratsExpirantSousNHeures(heures);
    }
}