package com.demo.cars.service;

import com.demo.cars.config.AppConfig;
import com.demo.cars.model.Car;
import com.demo.cars.repository.CarRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;

@Service
public class CarService {

    private final AppConfig appConfig;
    private final CarRepository carRepository;

    public CarService(AppConfig appConfig, CarRepository carRepository) {
        this.appConfig = appConfig;
        this.carRepository = carRepository;
    }

    @Transactional(readOnly = true)
    public List<Car> getCars(int count, String sortBy) {
        List<Car> cars = carRepository.findAll();

        if (appConfig.isSortingEnabled() && sortBy != null && !sortBy.isEmpty()) {
            if (!appConfig.getSortableFields().contains(sortBy)) {
                throw new IllegalArgumentException("Сортирока по данным полям невозможна!");
            }
            Comparator<Car> comparator = switch (sortBy) {
                case "brand" -> Comparator.comparing(Car::getBrand);
                case "model" -> Comparator.comparing(Car::getModel);
                case "year" -> Comparator.comparingInt(Car::getYear);
                default -> throw new IllegalArgumentException("Недопустимое поле для сортировки!");
            };
            cars = cars.stream()
                    .sorted(comparator)
                    .toList();
        }

        int limit = Math.min(count, Math.min(cars.size(), appConfig.getMaxCar()));

        return cars.subList(0, limit);
    }

    @Transactional
    public void addCar(Car car) {
        carRepository.save(car);
    }
}
