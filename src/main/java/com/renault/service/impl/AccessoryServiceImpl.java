package com.renault.service.impl;

import com.renault.dto.AccessoryDTO;
import com.renault.exception.ResourceNotFoundException;
import com.renault.mapper.AccessoryMapper;
import com.renault.model.*;
import com.renault.repository.*;
import com.renault.service.AccessoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AccessoryServiceImpl implements AccessoryService {
    private final AccessoryRepository accessoryRepository;
    private final VehicleRepository vehicleRepository;
    private final AccessoryMapper accessoryMapper;
    private final MessageSource messageSource;

    @Override
    public AccessoryDTO addAccessoryToVehicle(AccessoryDTO accessoryDTO) {
        Vehicle vehicle = vehicleRepository.findById(accessoryDTO.vehicleId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        messageSource.getMessage(
                                "vehicle.not-found",
                                null,
                                LocaleContextHolder.getLocale())));

        Accessory accessory = accessoryMapper.toEntity(accessoryDTO);
        accessory.setVehicle(vehicle);

        return accessoryMapper.toDto(accessoryRepository.save(accessory));
    }

    @Override
    public List<AccessoryDTO> getAccessoriesByVehicle(Long vehicleId) {
        return accessoryRepository.findByVehicleId(vehicleId)
                .stream().map(accessoryMapper::toDto).toList();
    }

    @Override
    public AccessoryDTO updateAccessory(Long id, AccessoryDTO accessoryDTO) {
        Accessory accessory = accessoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        messageSource.getMessage(
                                "accessory.not-found",
                                null,
                                LocaleContextHolder.getLocale())));

        accessory.setName(accessoryDTO.name());
        accessory.setDescription(accessoryDTO.description());
        accessory.setPrice(accessoryDTO.price());
        accessory.setType(accessoryDTO.type());

        return accessoryMapper.toDto(accessoryRepository.save(accessory));
    }

    @Override
    public void deleteAccessory(Long id) {
        accessoryRepository.deleteById(id);
    }
}
