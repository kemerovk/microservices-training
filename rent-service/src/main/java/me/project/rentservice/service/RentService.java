package me.project.rentservice.service;

import me.project.common.dto.RentRequest;
import me.project.common.dto.RentResponse;

import java.util.List;

public interface RentService {
    RentResponse startRent(RentRequest rentRequest);

    RentResponse stopRent(Long id);

    List<RentResponse> getRents();
}
