package me.project.rentservice.service.impl;

import lombok.RequiredArgsConstructor;
import me.project.common.dto.RentRequest;
import me.project.common.dto.RentResponse;
import me.project.common.dto.Status;
import me.project.rentservice.model.Rent;
import me.project.rentservice.repository.RentRepository;
import me.project.rentservice.service.Mapper;
import me.project.rentservice.service.RentService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RentServiceImpl implements RentService {
    private final RentRepository rentRepository;

    @Override
    public RentResponse startRent(RentRequest rentRequest) {
        Rent rent = Mapper.dtoToRent(rentRequest);
        Rent savedRent = rentRepository.save(rent);
        return Mapper.rentToDto(savedRent);
    }

    @Override
    public RentResponse stopRent(Long id) {
        if (rentRepository.findById(id).isPresent()) {
            Rent rent = rentRepository.findById(id).get();
            rent.setRentEnd(LocalDateTime.now());
            rent.setStatus(Status.COMPLETED);
            return Mapper.rentToDto(rentRepository.save(rent));
        }
        throw new RuntimeException("Rent not found");
    }

    @Override
    public List<RentResponse> getRents() {
        return rentRepository
                .findAll()
                .stream()
                .map(Mapper::rentToDto)
                .toList();
    }
}
