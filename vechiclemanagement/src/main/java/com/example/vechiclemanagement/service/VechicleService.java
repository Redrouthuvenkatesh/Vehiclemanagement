package com.example.vechiclemanagement.service;

import java.security.Principal;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale.Category;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.vechiclemanagement.dto.UpdateDTO;
import com.example.vechiclemanagement.dto.VehicleRequestDTO;
import com.example.vechiclemanagement.dto.VehicleResponseDTO;
import com.example.vechiclemanagement.model.User;
import com.example.vechiclemanagement.model.Vehicle;
import com.example.vechiclemanagement.model.*;
import com.example.vechiclemanagement.repository.CategoryRepository;
import com.example.vechiclemanagement.repository.UserRepository;
import com.example.vechiclemanagement.repository.VehicleRepository;

@Service
public class VechicleService {

    private final CategoryRepository categoryRepository;


    @Autowired
    private VehicleRepository vehicleRepository;

    @Autowired
    private UserRepository userRepository;

    VechicleService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<Vehicle> findbykeyword(String keyword) {

        String searchword=keyword.toLowerCase();
        //ArrayList<Vehicle>resuList=new ArrayList<>();
       // List<Vehicle>aVehicles=vehicleRepository.findAll();

        List<Vehicle>allVehicles=vehicleRepository.findByModelContainingIgnoreCaseOrBrandContainingIgnoreCase(searchword, searchword);
        return allVehicles;

    //    for (Vehicle vehicle : aVehicles) {


    //     if((vehicle.getBrand()!=null && vehicle.getBrand().equalsIgnoreCase(searchword)) || (vehicle.getModel()!=null && vehicle.getModel().equalsIgnoreCase(searchword))){

    //         resuList.add(vehicle);

    //     }
        
    //    }
    //    return resuList;


    


    }

    public VehicleResponseDTO addvehicle(VehicleRequestDTO vRequestDTO, Principal principal) {

    
    User owner = userRepository.findByUsername(principal.getName());
    if (owner == null) {
        throw new UsernameNotFoundException("Owner not found");
    }
    

    // 2. Check if category exists
    Optional<com.example.vechiclemanagement.model.Category> category = categoryRepository.findById(vRequestDTO.getCategoryId());

    if(category.isEmpty()){
        throw new IllegalArgumentException("category not found...");
    }
    Vehicle existingVehicle=vehicleRepository.findByModelContainingIgnoreCaseAndBrandContainingIgnoreCaseAndOwner_UserId(vRequestDTO.getModel(),vRequestDTO.getBrand(),owner.getUserId());
    if(existingVehicle!=null){
        throw new RuntimeException("vehicle alreday presnet......");
    }

    Vehicle vehicle = new Vehicle();
    vehicle.setBrand(vRequestDTO.getBrand());
    vehicle.setModel(vRequestDTO.getModel());
    vehicle.setCategory(category.get());
    vehicle.setOwner(owner);
    vehicleRepository.save(vehicle);

    VehicleResponseDTO vDto = new VehicleResponseDTO();
    vDto.setVehicleId(vehicle.getVehicleId());
    vDto.setBrand(vehicle.getBrand());
    vDto.setModel(vehicle.getModel());

    return vDto;
}

    public List<VehicleResponseDTO> getAll(Principal principal) {

        String username=principal.getName();

        List<Vehicle>allVehicles=vehicleRepository.findByOwner_Username(username);

        return allVehicles.stream().map(vehicle->{

            VehicleResponseDTO vDto=new VehicleResponseDTO();
            vDto.setBrand(vehicle.getBrand());
            vDto.setModel(vehicle.getModel());
            vDto.setVehicleId(vehicle.getVehicleId());

            return vDto;



        }).toList();

    }

    public UpdateDTO updatevehicle(UpdateDTO updateRequest, Principal principal,Long id) {

        String ownername=principal.getName();

        User owner=userRepository.findByUsername(ownername);

        Optional<Vehicle> vehicle=vehicleRepository.findById(id);

        if(vehicle.isEmpty()){
            throw new RuntimeException("vehicle not found..........");
        }
        if(!(owner.getUserId().equals(vehicle.get().getOwner().getUserId()))){
            throw new AccessDeniedException("user not have access to update............");
        }
        Vehicle actVehicle=vehicle.get();

        actVehicle.setBrand(updateRequest.getBrand());
        actVehicle.setModel(updateRequest.getModel());
        vehicleRepository.save(actVehicle);

        UpdateDTO uDto=new UpdateDTO();
        uDto.setBrand(actVehicle.getBrand());
        uDto.setModel(actVehicle.getModel());
        return uDto;

        
    }

   

}
