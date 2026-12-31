package tn.zynix.zynix.Service;

import tn.zynix.zynix.entity.Contrat;
import java.util.List;

public interface IContratService {

    Contrat addContrat(Contrat contrat);

    List<Contrat> findAllContrats();

    Contrat findContratById(Long id);

    Contrat updateContrat(Contrat contrat);

    void deleteContrat(Long id);

    List<Contrat> findContratsByClientNomAndPrenom(String nom, String prenom);

    List<Contrat> findContratsExpirantSousNHeures(int heures);
}