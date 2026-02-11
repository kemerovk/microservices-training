package me.project.rentservice.service;

import me.project.common.dto.RentRequest;
import me.project.common.dto.RentResponse;
import me.project.common.dto.Status;
import me.project.rentservice.model.Rent;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class Mapper {
    public static RentResponse rentToDto(Rent rent) {
        return new RentResponse(rent.getId(),
                rent.getUserId(),
                rent.getCarId(),
                rent.getStatus(),
                rent.getRentStart(),
                rent.getRentEnd());
    }

    public static Rent dtoToRent(RentRequest rentRequest) {
        Rent rent = new Rent();
        rent.setRentStart(LocalDateTime.now());
        rent.setUserId(rentRequest.user_id());
        rent.setCarId(rentRequest.car_id());
        return rent;
    }
}
