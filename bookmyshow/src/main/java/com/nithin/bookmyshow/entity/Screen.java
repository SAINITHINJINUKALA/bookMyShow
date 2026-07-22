package com.nithin.bookmyshow.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "screens")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Screen {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long screenId;

    private Movie movie;

    private Theatre theatre;

    private LocalDateTime showTime;

    private Integer availableSeats;

    private Double pricePerSeat;

}
