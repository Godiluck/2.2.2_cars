package com.demo.cars;

import com.demo.cars.model.Car;
import com.demo.cars.service.CarService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final CarService carService;

    public DataLoader(CarService carService) {
        this.carService = carService;
    }

    @Override
    public void run(String... args) {
        carService.addCar(new Car("Toyota", "Corolla", 2020));
        carService.addCar(new Car("Honda", "Civic", 2019));
        carService.addCar(new Car("Ford", "Mustang", 2021));
        carService.addCar(new Car("BMW", "X5", 2018));
        carService.addCar(new Car("Audi", "A4", 2022));
        carService.addCar(new Car("Mercedes-Benz", "C-Class", 2020));
    }
}
