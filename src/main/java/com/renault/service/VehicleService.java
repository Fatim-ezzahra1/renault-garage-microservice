package com.renault.service;

import com.renault.dto.VehicleDTO;

import java.util.List;

public interface VehicleService {
    VehicleDTO addVehicleToGarage(VehicleDTO dto);
    List<VehicleDTO> getVehiclesByGarage(Long garageId);
    List<VehicleDTO> getVehiclesByModel(String model);
    VehicleDTO updateVehicle(Long id, VehicleDTO vehicleDTO);
    List<VehicleDTO> getAllVehicles();
    VehicleDTO getVehicleById(Long id);
    void deleteVehicle(Long id);
}
