package tn.zynix.zynix.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TopClientDTO {

    private Long idClient;
    private String nom;
    private String prenom;
    private String email;
    private Long nombreReservations;
}
