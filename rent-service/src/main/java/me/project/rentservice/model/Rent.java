package me.project.rentservice.model;

import jakarta.persistence.*;
import lombok.Data;
import me.project.common.dto.Status;

import java.time.LocalDateTime;

@Entity()
@Table(name = "rent")
@Data
public class Rent {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id")
    private Long userId;

    @Column(name = "car_id")
    private Long carId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false,
    columnDefinition = "VARCHAR(20) DEFAULT 'ACTIVE'")
    private Status status;

    @Column(name = "rent_start")
    private LocalDateTime rentStart;

    @Column(name = "rent_end")
    private LocalDateTime rentEnd;
}
