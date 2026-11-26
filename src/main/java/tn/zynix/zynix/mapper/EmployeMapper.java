
package tn.zynix.zynix.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.zynix.zynix.employe.EmployeRequestDTO;
import tn.zynix.zynix.employe.EmployeResponseDTO;
import tn.zynix.zynix.entity.Employe;

@Mapper(componentModel = "spring")
public interface EmployeMapper {

    @Mapping(target = "idEmploye", ignore = true)
    @Mapping(target = "agence", ignore = true)
    Employe toEntity(EmployeRequestDTO dto);

    @Mapping(target = "idAgence", source = "agence.idAgence")
    @Mapping(target = "nomAgence", source = "agence.nom")
    EmployeResponseDTO toResponseDTO(Employe employe);
}
