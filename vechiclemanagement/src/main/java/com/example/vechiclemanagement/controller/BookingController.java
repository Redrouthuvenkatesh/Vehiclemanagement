package com.example.vechiclemanagement.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.vechiclemanagement.dto.BookingDTO;
import com.example.vechiclemanagement.dto.UpdateBookingDTO;
import com.example.vechiclemanagement.dto.VehicleDTO;
import com.example.vechiclemanagement.dto.VehicleResponseDTO;
import com.example.vechiclemanagement.service.BookingService;

@RestController
@RequestMapping("/auth/customer")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    // @PostMapping("/book")
    // @PreAuthorize("hasRole('CUSTOMER')")
    // public ResponseEntity<?>registerBooking(@RequestBody VehicleDTO vehicleDTO, Principal principal){

        

    //     try {
            
    //         BookingDTO bookingDTO=bookingService.register(vehicleDTO,principal);
    //         if(bookingDTO==null){
    //             return ResponseEntity.status(404).body("vehicle Not found");
    //         }
    //         return ResponseEntity.status(201).body(bookingDTO);
            
    //     } catch (Exception e) {

    //         System.out.println("Error occur while booking"+ e.getMessage());
    //         return ResponseEntity.badRequest().build();

    //     }


    // }
    // @GetMapping("/book/list")
    // @PreAuthorize("hasRole('CUSTOMER')")
    // public ResponseEntity<?>getAllvehiclesBookedByuser(Principal principal){
    //     List<VehicleResponseDTO>allVechiles=bookingService.getAll(principal);

    //     if(allVechiles.isEmpty()){
    //         return ResponseEntity.status(404).build();
    //     }
    //     return ResponseEntity.ok(allVechiles);
    // }

    // @PutMapping("/book/update")
    // @PreAuthorize("hasRole('CUSTOMER')")
    // public ResponseEntity<?>updateBooking(@RequestBody UpdateBookingDTO uBookingDTO,Principal principal){

    //     try {

    //         boolean update=bookingService.updateBooking(uBookingDTO,principal);
    //         if(!update){
    //             return ResponseEntity.badRequest().body("Booking not found For user......"+ principal.getName());
    //         }
    //         return ResponseEntity.ok().build();
            
    //     } catch (UsernameNotFoundException e) {
    //         System.out.println(" error occcured while Booking..."+ e.getMessage());
    //         return ResponseEntity.notFound().build();

    //     }catch(RuntimeException e){
    //         return ResponseEntity.status(409).build();
    //     }
    // }

    // @DeleteMapping("/book/delete/{id}")
    // @PreAuthorize("hasRole('CUSTOMER')")
    // public ResponseEntity<?>deleteBooking(@PathVariable Long id,Principal principal){
    //     return bookingService.deleteBooking(id,principal);

    // }

    @PostMapping("/book")
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<?>registerBooking(@RequestBody VehicleDTO vehicleDTO, Authentication authentication){

        System.out.println(">>> Controller method HIT");

        VehicleResponseDTO vDto=bookingService.register(vehicleDTO, authentication);
        if(vDto!=null){

            return ResponseEntity.status(200).body(vDto);
        }
        return ResponseEntity.status(400).build();

    }

    @PutMapping("/update")
    @PreAuthorize("hasRole('CUSTOMER')")

    public ResponseEntity<?>updateBooking(@RequestBody UpdateBookingDTO uBookingDTO, Authentication authentication){

        boolean update=bookingService.updateBooking(uBookingDTO,authentication);

        if(update){
            return ResponseEntity.status(200).body("SuccessFully updated to new booking date....");
        }
        return ResponseEntity.status(400).build();


    }

    @GetMapping("/book/list")
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<?>getAllVehiclesBookedByUser(Authentication authentication){

        List<?>allList=bookingService.getAllVehicles(authentication);

        if(allList.isEmpty()){
            return ResponseEntity.status(400).build();
        }
        return ResponseEntity.ok(allList);


    }

    @DeleteMapping("/book/delete/{id}")
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<?>deleteBooking(@PathVariable Long id, Authentication authentication){

        return bookingService.deleteBooking(id,authentication);


    }



























}

