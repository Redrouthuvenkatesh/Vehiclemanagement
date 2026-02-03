package com.example.vechiclemanagement.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class UpdateBookingDTO {
    private Long bookingId;

    private LocalDate bookingDate;

}
