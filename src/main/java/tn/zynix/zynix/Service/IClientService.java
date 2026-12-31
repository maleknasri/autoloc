
package tn.zynix.zynix.Service;

import tn.zynix.zynix.dto.TopClientDTO;
import tn.zynix.zynix.entity.Client;

import java.util.List;

public interface IClientService {

    Client addClient(Client Client);

    List<Client> findAllClients();

    Client findClientById(Long id);

    Client updateClient(Client client);

    void deleteClient(Long id);

    List<TopClientDTO> findTop5Clients();
}