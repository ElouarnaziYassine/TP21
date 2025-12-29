package com.example.servicecar.entities;

public class Client {

    private Long id;

    private String nom;

    private Float age;

    public Client() {
    }

    public Long getId() {
        return this.id;
    }

    public String getNom() {
        return this.nom;
    }

    public Float getAge() {
        return this.age;
    }

    public void setId(final Long id) {
        this.id = id;
    }

    public void setNom(final String nom) {
        this.nom = nom;
    }

    public void setAge(final Float age) {
        this.age = age;
    }
}