
package tn.zynix.zynix.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.zynix.zynix.entity.Maintenance;

public interface MaintenanceRepository extends JpaRepository<Maintenance, Long> {
}
