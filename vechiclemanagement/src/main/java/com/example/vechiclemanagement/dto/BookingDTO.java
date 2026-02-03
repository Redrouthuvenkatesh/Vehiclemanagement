package com.example.vechiclemanagement.dto;

import java.time.LocalDate;

import com.example.vechiclemanagement.model.Vehicle;

import lombok.Data;

@Data
public class BookingDTO {

    private Long bookingId;

    private VehicleResponseDTO VehicleResponseDTO;

    private UserDTO userDTO;

    private LocalDate bookingDate;




}
