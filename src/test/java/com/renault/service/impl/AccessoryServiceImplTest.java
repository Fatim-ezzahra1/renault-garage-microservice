package com.renault.service.impl;

import com.renault.dto.AccessoryDTO;
import com.renault.exception.ResourceNotFoundException;
import com.renault.mapper.AccessoryMapper;
import com.renault.model.*;
import com.renault.model.enums.AccessoryType;
import com.renault.repository.*;
import org.junit.jupiter.api.*;
import org.mockito.*;
import org.springframework.context.MessageSource;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.math.BigDecimal;
import java.util.*;

public class AccessoryServiceImplTest {

    @Mock
    private AccessoryRepository accessoryRepository;

    @Mock
    private VehicleRepository vehicleRepository;

    @Mock
    private AccessoryMapper accessoryMapper;

    @Mock
    private MessageSource messageSource;

    @InjectMocks
    private AccessoryServiceImpl accessoryService;

    private AccessoryDTO accessoryDTO;
    private Accessory accessoryEntity;
    private Vehicle vehicleEntity;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        vehicleEntity = new Vehicle();
        vehicleEntity.setId(1L);

        accessoryDTO = new AccessoryDTO(1L, "GPS", "Navigation", BigDecimal.valueOf(200), AccessoryType.ELECTRONIC, 1L);
        accessoryEntity = new Accessory();
        accessoryEntity.setId(1L);
        accessoryEntity.setName("GPS");
    }

    @Test
    void addAccessoryToVehicle_shouldSaveAndReturnDTO() {
        when(vehicleRepository.findById(1L)).thenReturn(Optional.of(vehicleEntity));
        when(accessoryMapper.toEntity(accessoryDTO)).thenReturn(accessoryEntity);
        when(accessoryRepository.save(accessoryEntity)).thenReturn(accessoryEntity);
        when(accessoryMapper.toDto(accessoryEntity)).thenReturn(accessoryDTO);

        AccessoryDTO result = accessoryService.addAccessoryToVehicle(accessoryDTO);

        assertEquals(accessoryDTO, result);
        assertEquals(vehicleEntity, accessoryEntity.getVehicle());
        verify(accessoryRepository).save(accessoryEntity);
    }

    @Test
    void addAccessoryToVehicle_shouldThrowExceptionIfVehicleNotFound() {
        when(vehicleRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> accessoryService.addAccessoryToVehicle(accessoryDTO));
        verify(accessoryRepository, never()).save(any());
    }

    @Test
    void getAccessoriesByVehicle_shouldReturnList() {
        when(accessoryRepository.findByVehicleId(1L)).thenReturn(List.of(accessoryEntity));
        when(accessoryMapper.toDto(accessoryEntity)).thenReturn(accessoryDTO);

        List<AccessoryDTO> result = accessoryService.getAccessoriesByVehicle(1L);

        assertEquals(1, result.size());
        assertEquals(accessoryDTO, result.get(0));
    }

    @Test
    void updateAccessory_shouldUpdateAndReturnDTO() {
        when(accessoryRepository.findById(1L)).thenReturn(Optional.of(accessoryEntity));
        when(accessoryRepository.save(accessoryEntity)).thenReturn(accessoryEntity);
        when(accessoryMapper.toDto(accessoryEntity)).thenReturn(accessoryDTO);

        AccessoryDTO result = accessoryService.updateAccessory(1L, accessoryDTO);

        assertEquals(accessoryDTO, result);
        assertEquals("GPS", accessoryEntity.getName());
        verify(accessoryRepository).save(accessoryEntity);
    }

    @Test
    void updateAccessory_shouldThrowIfNotFound() {
        when(accessoryRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> accessoryService.updateAccessory(1L, accessoryDTO));
        verify(accessoryRepository, never()).save(any());
    }

    @Test
    void deleteAccessory_shouldCallRepositoryDelete() {
        accessoryService.deleteAccessory(1L);
        verify(accessoryRepository).deleteById(1L);
    }
}
