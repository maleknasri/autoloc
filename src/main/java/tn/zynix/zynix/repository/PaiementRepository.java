
package tn.zynix.zynix.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.zynix.zynix.entity.Paiement;

public interface PaiementRepository extends JpaRepository<Paiement, Long> {
}
