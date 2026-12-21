package ru.group.lab3;

import ru.group.lab3.Clients;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClientsRepository
        extends JpaRepository<Clients, Long> {

    List<Clients> findBySurnameContainingIgnoreCase(String surname);
}

