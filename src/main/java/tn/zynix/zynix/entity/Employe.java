package tn.zynix.zynix.entity;

import jakarta.persistence.*;
import lombok.*;
import tn.zynix.zynix.entity.enums.RoleEmploye;

@Entity
@Table(name = "employe")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class Employe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEmploye;

    private String nom;
    private String prenom;

    @Enumerated(EnumType.STRING)
    private RoleEmploye role;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_agence")
    private Agence agence;
}