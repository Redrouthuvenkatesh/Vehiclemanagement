package com.example.vechiclemanagement.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class VehicleDTO {

    private Long vehicleId;
    private LocalDate bookingDate;

}
