package com.demo.cars.contoller;

import com.demo.cars.config.AppConfig;
import com.demo.cars.model.Car;
import com.demo.cars.service.CarService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Objects;


@Controller
public class CarController {

    private final CarService carService;

    private final AppConfig appConfig;

    public CarController(CarService carService, AppConfig appConfig) {
        this.carService = carService;
        this.appConfig = appConfig;
    }

    @GetMapping("/cars")
    public String getCars(
            @RequestParam(value = "count", required = false) Integer count,
            @RequestParam(value = "sortBy", required = false) String sortBy,
            Model model) {

        int limit = Objects.requireNonNullElseGet(count, appConfig::getMaxCar);

        try {
            List<Car> cars = carService.getCars(limit, sortBy);
            model.addAttribute("cars", cars);
            return "cars";
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
        }
    }
}
