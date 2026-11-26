
package tn.zynix.zynix.Service;

import tn.zynix.zynix.entity.Maintenance;
import java.util.List;

public interface IMaintenanceService {

    Maintenance addMaintenance(Maintenance maintenance);

    Maintenance updateMaintenance(Maintenance maintenance);

    Maintenance getMaintenanceById(Long id);

    List<Maintenance> getAllMaintenances();

    void deleteMaintenance(Long id);

    List<Maintenance> rechercher(String keyword);
}
