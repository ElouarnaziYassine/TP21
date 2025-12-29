package com.example.servicecar.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;

@Entity
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String marque;

    private String modele;

    private Long clientId;

    @Transient
    private Client client;

    public Car() {
    }

    public Car(final Long id, final String marque, final String modele, final Long clientId) {
        this.id = id;
        this.marque = marque;
        this.modele = modele;
        this.clientId = clientId;
    }

    public Long getId() {
        return this.id;
    }

    public void setId(final Long id) {
        this.id = id;
    }

    public String getMarque() {
        return this.marque;
    }

    public void setMarque(final String marque) {
        this.marque = marque;
    }

    public String getModele() {
        return this.modele;
    }

    public void setModele(final String modele) {
        this.modele = modele;
    }

    public Long getClientId() {
        return this.clientId;
    }

    public void setClientId(final Long clientId) {
        this.clientId = clientId;
    }

    public Client getClient() {
        return this.client;
    }

    public void setClient(final Client client) {
        this.client = client;
    }
}