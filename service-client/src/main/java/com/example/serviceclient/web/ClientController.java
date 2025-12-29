package com.example.serviceclient.web;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.serviceclient.entities.Client;
import com.example.serviceclient.repositories.ClientRepository;

@RestController
@RequestMapping("/api/clients")
public class ClientController {

    private final ClientRepository clientRepository;

    public ClientController(final ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    @GetMapping
    public List<Client> findAll() {
        return this.clientRepository.findAll();
    }

    @GetMapping("/{clientId}")
    public Client findById(@PathVariable final Long clientId) {
        return this.clientRepository.findById(clientId).orElse(null);
    }

    @PostMapping
    public Client save(@RequestBody final Client clientData) {
        return this.clientRepository.save(clientData);
    }
}