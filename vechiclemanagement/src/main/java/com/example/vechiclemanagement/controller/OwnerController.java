package com.example.vechiclemanagement.controller;


import java.nio.file.attribute.UserPrincipalNotFoundException;
import java.security.Principal;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.vechiclemanagement.dto.UpdateDTO;
import com.example.vechiclemanagement.dto.VehicleRequestDTO;
import com.example.vechiclemanagement.dto.VehicleResponseDTO;
import com.example.vechiclemanagement.model.Vehicle;
import com.example.vechiclemanagement.service.VechicleService;

@RestController
@RequestMapping("/owner/vehicle")
public class OwnerController {
    @Autowired
    private VechicleService vechicleService;

    @PostMapping("/add")
    @PreAuthorize("hasRole('OWNER')")
    public ResponseEntity<?>Addvehicle(@RequestBody VehicleRequestDTO vRequestDTO,Principal principal){
        try {


            VehicleResponseDTO vehicleResponseDTO=vechicleService.addvehicle(vRequestDTO,principal);

            if(vehicleResponseDTO==null){
                return ResponseEntity.noContent().build();

            }
            return ResponseEntity.ok(vehicleResponseDTO);
            
        } catch (UsernameNotFoundException e) {
            return ResponseEntity.badRequest().body("User not Found");

        } catch(RuntimeException e){
            return ResponseEntity.status(409).body("Vehicle alreday exists , you can not add second time......");
        } catch(Exception e){
            return ResponseEntity.badRequest().build();
        }

    }

    @GetMapping("/list")
    @PreAuthorize("hasRole('OWNER')")
    public ResponseEntity<?>getAllvehicles(Principal principal){

        List<VehicleResponseDTO>allVechiles=vechicleService.getAll(principal);

        if(allVechiles.isEmpty()){
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(allVechiles);
    }
    @PutMapping("/vehicle/{id}")
    @PreAuthorize("hasRole('OWNER')")
    public ResponseEntity<?> updateVehicle(
            @RequestBody UpdateDTO updateRequest,
            @PathVariable Long id,
            Principal principal) {

        try {
            UpdateDTO updated = vechicleService.updatevehicle(updateRequest, principal, id);
            return ResponseEntity.ok(updated);

        } catch (UsernameNotFoundException e) {
            return ResponseEntity.status(404).body("Owner not found");

        } catch (AccessDeniedException e) {
            return ResponseEntity.status(403).body("Access denied");

        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(e.getMessage());

        } catch (Exception e) {
            return ResponseEntity.status(500).body("Something went wrong");
        }
    }



}
