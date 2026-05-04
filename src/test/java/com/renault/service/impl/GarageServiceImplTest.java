package com.renault.service.impl;

import com.renault.dto.GarageDTO;
import com.renault.exception.ResourceNotFoundException;
import com.renault.mapper.GarageMapper;
import com.renault.model.*;
import com.renault.model.enums.FuelType;
import com.renault.repository.GarageRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.context.MessageSource;
import org.springframework.data.domain.*;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GarageServiceImplTest {
    @Mock
    private GarageRepository garageRepository;

    @Mock
    private GarageMapper garageMapper;

    @Mock
    private MessageSource messageSource;

    @InjectMocks
    private GarageServiceImpl garageService;

    private GarageDTO garageDTO;
    private Garage garageEntity;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        garageDTO = new GarageDTO(1L, "Garage A", "123 Street", "0123456789", "garage@example.com", null);
        garageEntity = new Garage();
        garageEntity.setId(1L);
        garageEntity.setName("Garage A");
        garageEntity.setAddress("123 Street");
        garageEntity.setPhoneNumber("0123456789");
        garageEntity.setEmail("garage@example.com");
    }

    @Test
    void createGarage_shouldSetOpeningTimesAndSave() {
        OpeningTime openingTime = new OpeningTime();
        garageEntity.setOpeningTimes(List.of(openingTime));

        when(garageMapper.toEntity(garageDTO)).thenReturn(garageEntity);
        when(garageRepository.save(garageEntity)).thenReturn(garageEntity);
        when(garageMapper.toDTO(garageEntity)).thenReturn(garageDTO);

        GarageDTO result = garageService.createGarage(garageDTO);

        assertEquals(garageDTO, result);
        assertSame(garageEntity, openingTime.getGarage());
        verify(garageRepository).save(garageEntity);
    }

    @Test
    void updateGarage_shouldUpdateAndReturnDTO() {
        when(garageRepository.findById(1L)).thenReturn(Optional.of(garageEntity));
        when(garageRepository.save(garageEntity)).thenReturn(garageEntity);
        when(garageMapper.toDTO(garageEntity)).thenReturn(garageDTO);

        GarageDTO result = garageService.updateGarage(1L, garageDTO);

        assertEquals(garageDTO, result);
        assertEquals("Garage A", garageEntity.getName());
        verify(garageRepository).save(garageEntity);
    }

    @Test
    void updateGarage_shouldThrowIfNotFound() {
        when(garageRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> garageService.updateGarage(1L, garageDTO));
        verify(garageRepository, never()).save(any());
    }

    @Test
    void deleteGarage_shouldCallRepositoryDelete() {
        garageService.deleteGarage(1L);
        verify(garageRepository).deleteById(1L);
    }

    @Test
    void getGarage_shouldReturnDTO() {
        when(garageRepository.findById(1L)).thenReturn(Optional.of(garageEntity));
        when(garageMapper.toDTO(garageEntity)).thenReturn(garageDTO);

        GarageDTO result = garageService.getGarage(1L);

        assertEquals(garageDTO, result);
    }

    @Test
    void getGarage_shouldThrowIfNotFound() {
        when(garageRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> garageService.getGarage(1L));
    }

    @Test
    void getAllGarages_shouldReturnPagedDTOs() {
        Page<Garage> page = new PageImpl<>(List.of(garageEntity));
        when(garageRepository.findAll(any(Pageable.class))).thenReturn(page);
        when(garageMapper.toDTO(garageEntity)).thenReturn(garageDTO);

        Page<GarageDTO> result = garageService.getAllGarages(Pageable.unpaged());

        assertEquals(1, result.getTotalElements());
        assertEquals(garageDTO, result.getContent().get(0));
    }

    @Test
    void searchGaragesByFuelType_shouldReturnList() {
        when(garageRepository.findGaragesByVehicleFuelType(FuelType.PETROL)).thenReturn(List.of(garageEntity));
        when(garageMapper.toDTO(garageEntity)).thenReturn(garageDTO);

        List<GarageDTO> result = garageService.searchGaragesByFuelType(FuelType.PETROL);

        assertEquals(1, result.size());
        assertEquals(garageDTO, result.get(0));
    }

    @Test
    void searchGaragesByAccessoryName_shouldReturnList() {
        when(garageRepository.findGaragesByAccessoryName("Oil Filter")).thenReturn(List.of(garageEntity));
        when(garageMapper.toDTO(garageEntity)).thenReturn(garageDTO);

        List<GarageDTO> result = garageService.searchGaragesByAccessoryName("Oil Filter");

        assertEquals(1, result.size());
        assertEquals(garageDTO, result.get(0));
    }
}
