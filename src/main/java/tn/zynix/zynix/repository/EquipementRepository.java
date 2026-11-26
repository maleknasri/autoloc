
package tn.zynix.zynix.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.zynix.zynix.entity.Equipement;

public interface EquipementRepository
        extends JpaRepository<Equipement, Long> {
}
