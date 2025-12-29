package com.example.servicecar.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.servicecar.entities.Client;
import com.example.servicecar.services.ClientApi;

@RestController
@RequestMapping("/api/test")
public class TestController {

    private final ClientApi clientApiService;

    public TestController(final ClientApi clientApiService) {
        this.clientApiService = clientApiService;
    }

    @GetMapping("/client/{clientId}")
    public Client testClientRetrieval(@PathVariable final Long clientId) {
        return this.clientApiService.findClientById(clientId);
    }
}