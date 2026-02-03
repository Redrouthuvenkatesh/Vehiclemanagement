package com.example.vechiclemanagement.repository;

import com.example.vechiclemanagement.model.User;
import com.example.vechiclemanagement.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

   

   

    

    List<Vehicle> findByModelContainingIgnoreCaseOrBrandContainingIgnoreCase(String searchword, String searchword2);

   

    Vehicle findByCategory_CategoryId(Long categoryId);



    Vehicle findByModelContainingIgnoreCaseAndBrandContainingIgnoreCaseAndOwner_UserId(String model, String brand,
            Long userId);



    List<Vehicle> findByOwner_Username(String username);



    Vehicle findByOwner_UserIdAndModelAndBrand(Long userId, String model, String brand);



    List<Vehicle> findByOwner(User user);



    



    


}
