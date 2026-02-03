package com.example.vechiclemanagement.dto;

import lombok.Data;

@Data
public class VehicleRequestDTO {
    private String brand;
    private String model;
    private Long categoryId;
    private String categoryName;
}

