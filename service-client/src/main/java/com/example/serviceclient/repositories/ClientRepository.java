package com.example.serviceclient.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.serviceclient.entities.Client;

public interface ClientRepository extends JpaRepository<Client, Long> {
}
