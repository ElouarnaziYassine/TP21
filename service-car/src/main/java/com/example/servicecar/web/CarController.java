package com.example.servicecar.web;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.servicecar.entities.Car;
import com.example.servicecar.repositories.CarRepository;
import com.example.servicecar.services.ClientApi;

@RestController
@RequestMapping("/api/cars")
public class CarController {

    private final CarRepository carRepository;

    private final ClientApi clientApiService;

    public CarController(final CarRepository carRepository, final ClientApi clientApiService) {
        this.carRepository = carRepository;
        this.clientApiService = clientApiService;
    }

    @PostMapping
    public Car save(@RequestBody final Car carData) {
        return this.carRepository.save(carData);
    }

    @GetMapping
    public List<Car> findAll() {
        List<Car> vehicleList = this.carRepository.findAll();

        vehicleList.forEach(vehicle -> {
            if (vehicle.getClientId() != null) {
                vehicle.setClient(this.clientApiService.findClientById(vehicle.getClientId()));
            }
        });

        return vehicleList;
    }

    @GetMapping("/byClient/{clientId}")
    public List<Car> findByClient(@PathVariable final Long clientId) {
        List<Car> clientVehicles = this.carRepository.findByClientId(clientId);

        clientVehicles.forEach(vehicle -> 
            vehicle.setClient(this.clientApiService.findClientById(clientId))
        );

        return clientVehicles;
    }
}