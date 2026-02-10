package me.project.carservice.service;


import me.project.carservice.model.Car;
import me.project.common.dto.CarRequest;
import me.project.common.dto.CarResponse;

import java.util.List;

public interface CarService {
    List<Car> getCars();
    List<Car> getAvailableCars();

    CarResponse getCarById(Long id);
    CarResponse createCar(CarRequest car);

    void setAvailability(Long id);

}
