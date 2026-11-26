package tn.zynix.zynix.Service;

import tn.zynix.zynix.entity.Agence;
import java.util.List;

public interface IAgenceService {

    Agence addAgence(Agence agence);

    List<Agence> findAllAgences();

    Agence findAgenceById(Long id);

    Agence updateAgence(Agence agence);

    void deleteAgence(Long id);
}