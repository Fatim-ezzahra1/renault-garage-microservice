package com.renault.service;

import com.renault.dto.AccessoryDTO;

import java.util.List;

public interface AccessoryService {
    AccessoryDTO addAccessoryToVehicle(AccessoryDTO dto);
    List<AccessoryDTO> getAccessoriesByVehicle(Long vehicleId);
    AccessoryDTO updateAccessory(Long id, AccessoryDTO dto);
    void deleteAccessory(Long id);
}
