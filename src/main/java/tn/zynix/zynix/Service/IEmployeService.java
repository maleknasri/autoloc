
package tn.zynix.zynix.Service;

import tn.zynix.zynix.employe.EmployeRequestDTO;
import tn.zynix.zynix.employe.EmployeResponseDTO;

import java.util.List;

public interface IEmployeService {

    EmployeResponseDTO addEmploye(EmployeRequestDTO dto);

    List<EmployeResponseDTO> findAllEmployes();

    EmployeResponseDTO findEmployeById(Long id);

    EmployeResponseDTO updateEmploye(Long id, EmployeRequestDTO dto);

    void deleteEmploye(Long id);

    EmployeResponseDTO desaffecterEmploye(Long idEmploye);

    EmployeResponseDTO affecterEmploye(Long idEmploye, Long idAgence);
}
