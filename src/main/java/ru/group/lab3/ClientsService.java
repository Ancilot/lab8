package ru.group.lab3;

import ru.group.lab3.Clients;
import ru.group.lab3.ClientsRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientsService {

    private final ClientsRepository clientsRepository;

    public ClientsService(ClientsRepository clientsRepository) {
        this.clientsRepository = clientsRepository;
    }

    // Получение клиента по ID
    public Clients findById(Long id) {
        return clientsRepository.findById(id)
                .orElse(null);
    }

    // Получение всех клиентов
    public List<Clients> findAll() {
        return clientsRepository.findAll();
    }

    // Поиск по фамилии
    public List<Clients> searchBySurname(String surname) {
        return clientsRepository
                .findBySurnameContainingIgnoreCase(surname);
    }

    // Добавление клиента
    public Clients save(Clients client) {
        return clientsRepository.save(client);
    }

    // Изменение клиента
    public Clients update(Long id, Clients client) {
        Clients existing = findById(id);

        if (existing == null) {
            return null;
        }

        existing.setSurname(client.getSurname());
        existing.setNameClient(client.getNameClient());
        existing.setPatrontmic(client.getPatrontmic());
        existing.setNumberClient(client.getNumberClient());
        existing.setEmail(client.getEmail());

        return clientsRepository.save(existing);
    }

    // Удаление клиента
    public boolean deleteById(Long id) {
        if (!clientsRepository.existsById(id)) {
            return false;
        }

        clientsRepository.deleteById(id);
        return true;
    }
}
