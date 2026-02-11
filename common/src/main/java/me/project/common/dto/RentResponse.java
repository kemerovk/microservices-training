package me.project.common.dto;

import java.time.LocalDateTime;

public record RentResponse (
        Long id,
        Long user_id,
        Long car_id,
        Status status,
        LocalDateTime begin,
        LocalDateTime end){
}
