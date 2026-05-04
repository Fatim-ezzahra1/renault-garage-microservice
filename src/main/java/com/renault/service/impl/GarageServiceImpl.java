package com.renault.service.impl;

import com.renault.dto.GarageDTO;
import com.renault.exception.ResourceNotFoundException;
import com.renault.mapper.*;
import com.renault.model.*;
import com.renault.model.enums.FuelType;
import com.renault.repository.GarageRepository;
import com.renault.service.GarageService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GarageServiceImpl implements GarageService {
    private final GarageRepository garageRepository;
    private final GarageMapper garageMapper;
    private final OpeningTimeMapper openingTimeMapper;
    private final MessageSource messageSource;


    @Override
    public GarageDTO createGarage(GarageDTO garageDTO) {
        var garage = garageMapper.toEntity(garageDTO);
        if (garage.getOpeningTimes() != null) {
            garage.getOpeningTimes().forEach(ot -> ot.setGarage(garage));
        }
        return garageMapper.toDTO(garageRepository.save(garage));
    }

    @Override
    public GarageDTO updateGarage(Long id, GarageDTO garageDTO) {
        Garage garage = garageRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        messageSource.getMessage(
                                "garage.not-found",
                                null,
                                LocaleContextHolder.getLocale())));

        garage.setName(garageDTO.name());
        garage.setAddress(garageDTO.address());
        garage.setPhoneNumber(garageDTO.phoneNumber());
        garage.setEmail(garageDTO.email());
        if (garageDTO.openingTimes() != null) {
            List<OpeningTime> newOpeningTimes=garageMapper.toEntity(garageDTO).getOpeningTimes();
            garage.getOpeningTimes().clear();
            newOpeningTimes.forEach(ot-> ot.setGarage(garage));
            garage.getOpeningTimes().addAll(newOpeningTimes);
        }
        //garage.setOpeningTimes((List<OpeningTime>) garageDTO.openingTimes());
        //garage.setOpeningTimes(openingTimeMapper.toEntityList(garageDTO.openingTimes()));

        return garageMapper.toDTO(garageRepository.save(garage));
    }

    @Override
    public void deleteGarage(Long id) {
        garageRepository.deleteById(id);
    }

    @Override
    public GarageDTO getGarage(Long id) {
        Garage garageEntity = garageRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        messageSource.getMessage(
                                "garage.not-found",
                                null,
                                LocaleContextHolder.getLocale())));
        return garageMapper.toDTO(garageEntity);
    }

    @Override
    public Page<GarageDTO> getAllGarages(Pageable pageable) {
        return garageRepository.findAll(pageable).map(garageMapper::toDTO);
    }

    @Override
    public List<GarageDTO> searchGaragesByFuelType(FuelType fuelType) {
        return garageRepository.findGaragesByVehicleFuelType(fuelType)
                .stream().map(garageMapper::toDTO).toList();
    }

    @Override
    public List<GarageDTO> searchGaragesByAccessoryName(String accessoryName) {
        return garageRepository.findGaragesByAccessoryName(accessoryName)
                .stream().map(garageMapper::toDTO).toList();
    }
}
