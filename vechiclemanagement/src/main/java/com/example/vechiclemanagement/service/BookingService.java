package com.example.vechiclemanagement.service;

import java.security.Principal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.vechiclemanagement.dto.BookingDTO;
import com.example.vechiclemanagement.dto.UpdateBookingDTO;
import com.example.vechiclemanagement.dto.UserDTO;
import com.example.vechiclemanagement.dto.VehicleDTO;
import com.example.vechiclemanagement.dto.VehicleResponseDTO;
import com.example.vechiclemanagement.model.Booking;
import com.example.vechiclemanagement.model.User;
import com.example.vechiclemanagement.model.Vehicle;
import com.example.vechiclemanagement.repository.BookingRepository;
import com.example.vechiclemanagement.repository.UserRepository;
import com.example.vechiclemanagement.repository.VehicleRepository;

@Service
public class BookingService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private VehicleRepository vehicleRepository;

    @Autowired
    private BookingRepository bookingRepository;

    public VehicleResponseDTO register(VehicleDTO vehicleDTO, Authentication authentication) {

        User user=userRepository.findByUsername(authentication.getName());

        if(user==null){
            throw new UsernameNotFoundException("User not found");
        }
        Optional<Vehicle> vehicle=vehicleRepository.findById(vehicleDTO.getVehicleId());
        if(vehicle.isEmpty()){

            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Vehicle not found with given id");
        }
        Vehicle actualVehicle=vehicle.get();

        Booking checkingBookingExists=bookingRepository.findByUserAndVehicle(user, actualVehicle);
        if(checkingBookingExists!=null){
            throw new ResponseStatusException(HttpStatus.CONFLICT,"Alreday booked");
        }
        Booking booking=bookingRepository.findByBookingDate(vehicleDTO.getBookingDate());
        if(booking!=null){
            throw new ResponseStatusException(HttpStatus.CONFLICT,"Already booked for this date. Plesae chooose another booking date");
        }

        
        Booking newBooking=new Booking();
        newBooking.setBookingDate(vehicleDTO.getBookingDate());
        newBooking.setUser(user);
        newBooking.setVehicle(actualVehicle);

        bookingRepository.save(newBooking);

        VehicleResponseDTO vDto=new VehicleResponseDTO();

        vDto.setBrand(newBooking.getVehicle().getBrand());
        vDto.setModel(newBooking.getVehicle().getModel());
        vDto.setVehicleId(newBooking.getVehicle().getVehicleId());

        return vDto;   
    }

    public boolean updateBooking(UpdateBookingDTO uBookingDTO, Authentication authentication) {

        User user=userRepository.findByUsername(authentication.getName());

        if(user==null){
            throw new UsernameNotFoundException("User not found");
        }

        Booking booking=bookingRepository.findByBookingId(uBookingDTO.getBookingId());

        if(booking==null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Booking not found.......");

        }
        Vehicle vehicle=booking.getVehicle();

        Booking existBookingForgivenDate=bookingRepository.findByVehicleAndBookingDate(vehicle,uBookingDTO.getBookingDate());

        if(existBookingForgivenDate!=null){
            throw new ResponseStatusException(HttpStatus.CONFLICT,"Alreday booking exists for this given date.");
        }
        booking.setBookingDate(uBookingDTO.getBookingDate());
        booking.setUser(user);
       bookingRepository.save(booking);

       return true;
        // List<Vehicle> vehicle=vehicleRepository.findByOwner_Username(user.getUsername());

        // if(vehicle.isEmpty()){
        //     throw new 
        // }


        

    }

    public List<?> getAllVehicles(Authentication authentication) {

        User user=userRepository.findByUsername(authentication.getName());

        if(user==null){
            throw new UsernameNotFoundException("User not found");
        }
        //List<Vehicle> vehicles=vehicleRepository.findByUser(user);

        List<Booking> bookings=bookingRepository.findByUser_Username(user.getUsername());

        if(bookings.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Vehicles not found for user");
        }

        return bookings.stream().map(booking->{

            Vehicle vehicle=booking.getVehicle();

            VehicleResponseDTO vDto=new VehicleResponseDTO();

            vDto.setBrand(vehicle.getBrand());
            vDto.setModel(vehicle.getModel());
            vDto.setVehicleId(vehicle.getVehicleId());

            return vDto;


        }).toList();



        



    }

    public ResponseEntity<?> deleteBooking(Long id, Authentication authentication) {

        User user=userRepository.findByUsername(authentication.getName());

        if(user==null){
            throw new UsernameNotFoundException("User not found");
        }
        if(id==null){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"id is null");
        }
        Optional<Booking> booking=bookingRepository.findById(id);

        if(booking.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Booking with given id is not found");
        }
        Booking booking2=booking.get();
        bookingRepository.delete(booking2);
        return ResponseEntity.status(204).build();
       // return ResponseEntity.status(400).build();
        




    }

    // public BookingDTO register(VehicleDTO vehicleDTO, Principal principal) {

    //     String username=principal.getName();

    //     User user=userRepository.findByUsername(username);

    //     if(user==null){
    //         throw new UsernameNotFoundException(" user not found"+ username+"Please register");
    //     }
    //     Optional<Vehicle> vehicle = vehicleRepository.findById(vehicleDTO.getVehicleId());
                                   

        

    //     if(vehicle.isEmpty()){
    //         System.out.println("vehicle Not found, please search for other vehicles");

    //         return null;
    //     }
    //     Vehicle actVehicle=vehicle.get();
    //     Booking existingbooking=bookingRepository.findByUserAndVehicle(user,actVehicle);

    //    if(existingbooking!=null){

    //     throw new RuntimeException("Alreday booked");

    //    }

    //    Booking booking=new Booking();
    //    booking.setUser(user);
    //    booking.setVehicle(actVehicle);
    //    booking.setBookingDate(vehicleDTO.getBookingDate());
    //    bookingRepository.save(booking);

    //    VehicleResponseDTO vResponseDTO=new VehicleResponseDTO();
    //    vResponseDTO.setBrand(actVehicle.getBrand());
    //    vResponseDTO.setModel(actVehicle.getModel());

    //    UserDTO userDTO=new UserDTO();
    //    userDTO.setUserId(user.getUserId());
       

    //    BookingDTO newBookingDTO=new BookingDTO();
    //    newBookingDTO.setBookingDate(booking.getBookingDate());
    //    newBookingDTO.setBookingId(booking.getBookingId());
    //    newBookingDTO.setVehicleResponseDTO(vResponseDTO);
    //    newBookingDTO.setUserDTO(userDTO);

    //    return newBookingDTO;
       



    // }

    // public List<VehicleResponseDTO> getAll(Principal principal) {

    //     String username=principal.getName();

        

    //     List<Booking>allBookings=bookingRepository.findByUser_Username(username);

    //     return allBookings.stream().map(booking->{
    //         Vehicle vehicle=booking.getVehicle();

    //         VehicleResponseDTO vDto=new VehicleResponseDTO();
    //         vDto.setVehicleId(vehicle.getVehicleId());
    //         vDto.setBrand(vehicle.getBrand());
    //         vDto.setModel(vehicle.getModel());

    //         return vDto;

    //     }).toList();




    // }

    // public boolean updateBooking(UpdateBookingDTO uBookingDTO, Principal principal) {

    //     String username=principal.getName();

    //     User user=userRepository.findByUsername(username);

    //     if(user==null){
    //         throw new UsernameNotFoundException(" user not found");
    //     }

    //     Optional<Booking> booking=bookingRepository.findById(uBookingDTO.getBookingId());

    //     if(booking.isEmpty()){
    //         return false;
    //     }
    //     Booking actualBooking=booking.get();
    //     Vehicle actuaVehicle=actualBooking.getVehicle();

    //     Booking checkingForBookingExists=bookingRepository.findByVehicleAndBookingDate(actuaVehicle,uBookingDTO.getBookingDate());

    //     if(checkingForBookingExists!=null){
    //         throw new RuntimeException("Booking alreday exists");
            
    //     }
    //     actualBooking.setBookingDate(uBookingDTO.getBookingDate());
    //     bookingRepository.save(actualBooking);
    //     return true;



    // }

    // public ResponseEntity<?> deleteBooking(Long id, Principal principal) {

    //     String username=principal.getName();
        

    //     User user=userRepository.findByUsername(username);

    //     if(user==null){
    //         return ResponseEntity.status(404).body("User not found......");
    //     }
    //     Booking booking=bookingRepository.findByBookingId(id);

    //     if(booking==null){
    //         return ResponseEntity.status(404).body("Booking not found");
    //     }
        
    //     User user2=booking.getUser();

    //     System.out.println("username from principal+.."+ username + user2.getUsername());
    //     System.out.println("username from principal+.."+ username + user2.getUsername());
    //     System.out.println("username from principal+.."+ username + user2.getUsername());
       

    //     if(username.equalsIgnoreCase(user2.getUsername()) && user.getUserId().equals(user2.getUserId())){
    //         bookingRepository.delete(booking);
    //         return ResponseEntity.status(200).body("Booking cancleed");
    //     }
    //     return ResponseEntity.status(403).body("Access Denied");



    // }

}
