package tn.zynix.zynix.Service;

import org.springframework.data.domain.PageRequest;
import tn.zynix.zynix.dto.TopClientDTO;
import tn.zynix.zynix.entity.Client;
import tn.zynix.zynix.repository.ClientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientService implements IClientService {

    private final ClientRepository clientRepository;

    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    @Override
    public Client addClient(Client client) {
        return clientRepository.save(client);
    }

    @Override
    public List<Client> findAllClients() {
        return clientRepository.findAll();
    }

    @Override
    public Client findClientById(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Client introuvable : " + id));
    }

    @Override
    public Client updateClient(Client client) {
        if (client.getIdClient() == null ||
                !clientRepository.existsById(client.getIdClient())) {
            throw new RuntimeException("Client introuvable");
        }

        return clientRepository.save(client);
    }

    @Override
    public void deleteClient(Long id) {
        if (!clientRepository.existsById(id)) {
            throw new RuntimeException("Client introuvable : " + id);
        }

        clientRepository.deleteById(id);
    }

    @Override
    public List<TopClientDTO> findTop5Clients() {
        return clientRepository.findTopClientsByReservations(PageRequest.of(0, 5));
    }
}