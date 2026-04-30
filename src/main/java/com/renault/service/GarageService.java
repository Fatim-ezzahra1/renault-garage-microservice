package com.renault.service;

import com.renault.dto.GarageDTO;
import com.renault.model.enums.FuelType;
import org.springframework.data.domain.*;

import java.util.List;

public interface GarageService {
    GarageDTO createGarage(GarageDTO garageDTO);
    GarageDTO updateGarage(Long id, GarageDTO garageDTO);
    void deleteGarage(Long id);
    GarageDTO getGarage(Long id);
    Page<GarageDTO> getAllGarages(Pageable pageable);
    List<GarageDTO> searchGaragesByFuelType(FuelType fuelType);
    List<GarageDTO> searchGaragesByAccessoryName(String accessoryName);
}
