package com.example.servicecar.services;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.example.servicecar.entities.Client;

@Service
public class ClientApi {

    private static final String SERVICE_CLIENT_URL = "http://SERVICE-CLIENT/api/clients/";

    private final WebClient.Builder webClientBuilder;

    public ClientApi(final WebClient.Builder webClientBuilder) {
        this.webClientBuilder = webClientBuilder;
    }

    public Client findClientById(final Long clientId) {
        return this.webClientBuilder.build()
                .get()
                .uri(SERVICE_CLIENT_URL + clientId)
                .retrieve()
                .bodyToMono(Client.class)
                .block();
    }
}