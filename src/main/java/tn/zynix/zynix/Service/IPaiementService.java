
package tn.zynix.zynix.Service;

import tn.zynix.zynix.entity.Paiement;
import java.util.List;

public interface IPaiementService {

    Paiement addPaiement(Paiement paiement);

    Paiement updatePaiement(Paiement paiement);

    Paiement getPaiementById(Long id);

    List<Paiement> getAllPaiements();

    void deletePaiement(Long id);

    List<Paiement> rechercher(String keyword);
}
