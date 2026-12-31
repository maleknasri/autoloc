package tn.zynix.zynix.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
public class ChiffreAffairesAgenceDTO {

    private Long idAgence;
    private String nomAgence;
    private String ville;
    private BigDecimal chiffreAffaires;

    public ChiffreAffairesAgenceDTO(Long idAgence, String nomAgence, String ville, BigDecimal chiffreAffaires) {
        this.idAgence = idAgence;
        this.nomAgence = nomAgence;
        this.ville = ville;
        this.chiffreAffaires = chiffreAffaires != null ? chiffreAffaires : BigDecimal.ZERO;
    }
}
