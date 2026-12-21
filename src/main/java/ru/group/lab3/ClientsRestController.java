package ru.group.lab3;


import ru.group.lab3.Clients;
import ru.group.lab3.ClientsService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/clients")
public class ClientsRestController {

    private final ClientsService clientsService;

    public ClientsRestController(ClientsService clientsService) {
        this.clientsService = clientsService;
    }

    // GET /v1/clients/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Clients> findById(@PathVariable Long id) {
        Clients client = clientsService.findById(id);

        if (client == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(client);
    }

    // GET /v1/clients
    // GET /v1/clients?surname=Иванов
    @GetMapping
    public ResponseEntity<List<Clients>> findAll(
            @RequestParam(required = false) String surname) {
// ответ в консоль
        if (surname != null && !surname.isBlank()) {
            return ResponseEntity.ok(
                    clientsService.searchBySurname(surname)
            );
        }

        return ResponseEntity.ok(clientsService.findAll());
    }
//@GetMapping
//public List<Clients> getAllClients() {
//    List<Clients> clients = clientsService.findAll();
//
//    System.out.println("Клиентов в ответе REST API: " + clients.size());
//
//    return clients;
//}

    // POST /v1/clients
    @PostMapping
    public ResponseEntity<Clients> save(@RequestBody Clients client) {
        Clients saved = clientsService.save(client);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(saved);
    }

    // PUT /v1/clients/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Clients> update(
            @PathVariable Long id,
            @RequestBody Clients client) {

        Clients updated = clientsService.update(id, client);

        if (updated == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updated);
    }

    // DELETE /v1/clients/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        boolean deleted = clientsService.deleteById(id);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}

