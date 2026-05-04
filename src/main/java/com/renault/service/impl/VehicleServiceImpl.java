package com.renault.service.impl;

import com.renault.dto.VehicleDTO;
import com.renault.event.VehicleCreatedEvent;
import com.renault.event.producer.VehicleEventProducer;
import com.renault.exception.*;
import com.renault.mapper.VehicleMapper;
import com.renault.model.*;
import com.renault.repository.*;
import com.renault.service.VehicleService;
import lombok.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VehicleServiceImpl implements VehicleService {
    private final VehicleRepository vehicleRepository;
    private final GarageRepository garageRepository;
    private final VehicleMapper vehicleMapper;
    private final VehicleEventProducer eventProducer;
    private final MessageSource messageSource;
    @Value("${max.vehicles.per.garage}")
    private int MAX_VEHICLES_PER_GARAGE;

    @Override
    public VehicleDTO addVehicleToGarage(VehicleDTO vehicleDTO) {
        Garage garage = garageRepository.findById(vehicleDTO.garageId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        messageSource.getMessage(
                                "garage.not-found",
                                null,
                                LocaleContextHolder.getLocale())));

        if (garage.getVehicles().size() >= MAX_VEHICLES_PER_GARAGE) {
            throw new GarageFullException(messageSource.getMessage(
                    "garage.full",
                    null,
                    LocaleContextHolder.getLocale()));
        }

        Vehicle vehicle = vehicleMapper.toEntity(vehicleDTO);
        vehicle.setGarage(garage);

        Vehicle vehicleEntity1 = vehicleRepository.save(vehicle);
        VehicleDTO result = vehicleMapper.toDto(vehicleEntity1);

        VehicleCreatedEvent event = VehicleCreatedEvent.builder()
                .id(vehicleEntity1.getId())
                .brand(vehicleEntity1.getBrand())
                .model(vehicleEntity1.getModel())
                .garageId(garage.getId())
                .build();
        eventProducer.sendEvent(event);

        return result;
    }

    @Override
    public List<VehicleDTO> getVehiclesByGarage(Long garageId) {
        if(!garageRepository.existsById(garageId)){
            throw new ResourceNotFoundException(
                    messageSource.getMessage(
                            "garage.not-found",
                            null,LocaleContextHolder.getLocale())
            );
        }
        return vehicleRepository.findByGarageId(garageId)
                .stream().map(vehicleMapper::toDto).toList();
    }

    @Override
    public List<VehicleDTO> getVehiclesByModel(String model) {
        return vehicleRepository.findByModelIgnoreCase(model)
                .stream().map(vehicleMapper::toDto).toList();
    }

    @Override
    public VehicleDTO updateVehicle(Long id, VehicleDTO vehicleDTO) {
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        messageSource.getMessage(
                                "vehicle.not-found",
                                null,
                                LocaleContextHolder.getLocale())));

        vehicle.setBrand(vehicleDTO.brand());
        vehicle.setManufactureYear(vehicleDTO.manufactureYear());
        vehicle.setFuelType(vehicleDTO.fuelType());
        vehicle.setModel(vehicleDTO.model());

        return vehicleMapper.toDto(vehicleRepository.save(vehicle));
    }

    @Override
    public List<VehicleDTO> getAllVehicles() {
        return vehicleRepository.findAll()
                .stream().map(vehicleMapper::toDto).toList();
    }

    @Override
    public VehicleDTO getVehicleById(Long id) {
        return vehicleRepository.findById(id)
                .map(vehicleMapper::toDto)
                .orElseThrow(() -> new ResourceNotFoundException(
                        messageSource.getMessage(
                                "garage.not-found",
                                null,
                                LocaleContextHolder.getLocale())));
    }

    @Override
    public void deleteVehicle(Long id) {
        vehicleRepository.deleteById(id);
    }
}
