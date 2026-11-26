
package tn.zynix.zynix.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.zynix.zynix.entity.Agence;
import tn.zynix.zynix.entity.Client;

public interface ClientRepository extends JpaRepository<Client, Long> {

}
