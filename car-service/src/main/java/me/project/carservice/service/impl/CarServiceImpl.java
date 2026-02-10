package me.project.carservice.service.impl;

import lombok.RequiredArgsConstructor;
import me.project.carservice.model.Car;
import me.project.carservice.repository.CarRepository;
import me.project.carservice.service.CarService;
import me.project.common.dto.CarRequest;
import me.project.common.dto.CarResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CarServiceImpl implements CarService {
    private static final Logger log = LoggerFactory.getLogger(CarServiceImpl.class);
    private final CarRepository carRepository;

    @Override
    public List<Car> getCars() {
        return carRepository.findAll();
    }

    @Override
    public List<Car> getAvailableCars() {
        return carRepository.findByAvailable(true);
    }

    @Override
    public CarResponse getCarById(Long id) {
        Car car = carRepository.findById(id).orElse(null);
        assert car != null;
        return new CarResponse(car.getId(), car.isAvailable());
    }

    @Override
    public CarResponse createCar(CarRequest car) {
        Car carEntity = new Car();
        carEntity.setAvailable(car.available());
        carRepository.save(carEntity);
        log.info("car: {}", carEntity);
        return new CarResponse(carEntity.getId(), carEntity.isAvailable());
    }

    @Override
    public void setAvailability(Long id) {
        Car car = carRepository.findById(id).orElse(null);
        assert car != null;
        car.setAvailable(!car.isAvailable());
        carRepository.save(car);
    }
}
