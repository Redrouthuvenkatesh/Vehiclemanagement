package com.example.vechiclemanagement.repository;

import com.example.vechiclemanagement.model.Booking;
import com.example.vechiclemanagement.model.User;
import com.example.vechiclemanagement.model.Vehicle;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    Booking findByUserAndVehicle(User user, Vehicle vehicle);

    List<Booking> findByUser_Username(String username);

    Booking findByBookingDate(LocalDate bookingDate);

    Booking findByVehicleAndBookingDate(Vehicle actuaVehicle, LocalDate bookingDate);

    Booking findByBookingId(Long id);

   // Booking findByUserAndVehicleAndBookingId(User user, Vehicle vehicle, LocalDate bookingDate);

    //Booking findByVehicleAndBookingId(Vehicle vehicle, LocalDate bookingDate);


}
