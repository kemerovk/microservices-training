package me.project.carservice.controller;

import lombok.RequiredArgsConstructor;
import me.project.carservice.model.Car;
import me.project.carservice.service.CarService;
import me.project.common.dto.CarRequest;
import me.project.common.dto.CarResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/cars")
@RequiredArgsConstructor
public class CarController {
    private static final Logger log = LoggerFactory.getLogger(CarController.class);
    private final CarService carService;

    @PostMapping
    public ResponseEntity<CarResponse> addCar(@RequestBody CarRequest car) {
        return ResponseEntity.ok(carService.createCar(car));
    }


    @GetMapping("get-all")
    public ResponseEntity<List<Car>> getAllCars() {
        return ResponseEntity.ok(carService.getCars());
    }

    @GetMapping("get-available")
    public ResponseEntity<List<Car>> getAvailableCars() {
        return ResponseEntity.ok(carService.getAvailableCars());
    }


    @PostMapping("{id}")
    public void updateCar(@PathVariable Long id) {
        carService.setAvailability(id);
        log.info("Car updated with id {}", id);
    }
}
