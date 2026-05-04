package com.renault.service.impl;

import com.renault.dto.VehicleDTO;
import com.renault.event.VehicleCreatedEvent;
import com.renault.event.producer.VehicleEventProducer;
import com.renault.exception.*;
import com.renault.mapper.VehicleMapper;
import com.renault.model.*;
import com.renault.model.enums.FuelType;
import com.renault.repository.*;
import org.junit.jupiter.api.*;
import org.mockito.*;
import org.springframework.context.MessageSource;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class VehicleServiceImplTest {

    @Mock
    private VehicleRepository vehicleRepository;

    @Mock
    private GarageRepository garageRepository;

    @Mock
    private VehicleMapper vehicleMapper;

    @Mock
    private MessageSource messageSource;


    @Mock
    private VehicleEventProducer eventProducer;

    @InjectMocks
    private VehicleServiceImpl vehicleService;

    private VehicleDTO vehicleDTO;
    private Vehicle vehicle;
    private Garage garage;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        vehicleDTO = new VehicleDTO(1L, "Renault", 2020, FuelType.PETROL, "Clio", 1L);
        vehicle = new Vehicle();
        vehicle.setId(1L);
        vehicle.setBrand("Renault");
        vehicle.setModel("Clio");

        garage = new Garage();
        garage.setId(1L);
        garage.setVehicles(new ArrayList<>());
    }


    @Test
    void addVehicleToGarage_shouldSaveVehicleAndSendEvent() {

        VehicleDTO vehicleDTO=new VehicleDTO(1L, "BMW", 2020, FuelType.DIESEL,"X5",1L);
        when(garageRepository.findById(1L)).thenReturn(Optional.of(garage));
        Garage garage= mock(Garage.class);
        when(vehicleMapper.toEntity(vehicleDTO)).thenReturn(vehicle);
        vehicle.setId(10L);
        when(vehicleRepository.save(vehicle)).thenReturn(vehicle);
        when(vehicleMapper.toDto(vehicle)).thenReturn(vehicleDTO);

        VehicleDTO result = vehicleService.addVehicleToGarage(vehicleDTO);

        assertEquals(vehicleDTO, result);
        verify(vehicleRepository).save(vehicle);
        verify(eventProducer).sendEvent(any(VehicleCreatedEvent.class));
    }

    @Test
    void addVehicleToGarage_shouldSaveVehicleAndSendEvent() {
        when(garageRepository.findById(1L)).thenReturn(Optional.of(garage));
        when(vehicleMapper.toEntity(vehicleDTO)).thenReturn(vehicle);
        when(vehicleRepository.save(vehicle)).thenReturn(vehicle);
        when(vehicleMapper.toDto(vehicle)).thenReturn(vehicleDTO);

        VehicleDTO result = vehicleService.addVehicleToGarage(vehicleDTO);

        assertEquals(vehicleDTO, result);
        verify(vehicleRepository).save(vehicle);
        verify(eventProducer).sendEvent(any(VehicleCreatedEvent.class));
    }

    @Test
    void addVehicleToGarage_shouldThrowIfGarageNotFound() {
        when(garageRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> vehicleService.addVehicleToGarage(vehicleDTO));
        verify(vehicleRepository, never()).save(any());
        verify(eventProducer, never()).sendEvent(any());
    }

    @Test
    void addVehicleToGarage_shouldThrowIfGarageIsFull() {
        List<Vehicle> fullList = new ArrayList<>();
        for (int i = 0; i < 50; i++) {
            fullList.add(new Vehicle());
        }
        garage.setVehicles(fullList);

        when(garageRepository.findById(1L)).thenReturn(Optional.of(garage));

        assertThrows(GarageFullException.class,
                () -> vehicleService.addVehicleToGarage(vehicleDTO));
        verify(vehicleRepository, never()).save(any());
        verify(eventProducer, never()).sendEvent(any());
    }

    @Test
    void getVehiclesByGarage_shouldReturnList() {
        when(vehicleRepository.findByGarageId(1L)).thenReturn(List.of(vehicle));
        when(vehicleMapper.toDto(vehicle)).thenReturn(vehicleDTO);

        List<VehicleDTO> result = vehicleService.getVehiclesByGarage(1L);

        assertEquals(1, result.size());
        assertEquals(vehicleDTO, result.get(0));
    }

    @Test
    void getVehiclesByModel_shouldReturnList() {
        when(vehicleRepository.findByModelIgnoreCase("Clio")).thenReturn(List.of(vehicle));
        when(vehicleMapper.toDto(vehicle)).thenReturn(vehicleDTO);

        List<VehicleDTO> result = vehicleService.getVehiclesByModel("Clio");

        assertEquals(1, result.size());
        assertEquals(vehicleDTO, result.get(0));
    }

    @Test
    void updateVehicle_shouldUpdateAndReturnDTO() {
        when(vehicleRepository.findById(1L)).thenReturn(Optional.of(vehicle));
        when(vehicleRepository.save(vehicle)).thenReturn(vehicle);
        when(vehicleMapper.toDto(vehicle)).thenReturn(vehicleDTO);

        VehicleDTO result = vehicleService.updateVehicle(1L, vehicleDTO);

        assertEquals(vehicleDTO, result);
        assertEquals("Renault", vehicle.getBrand());
        verify(vehicleRepository).save(vehicle);
    }

    @Test
    void updateVehicle_shouldThrowIfNotFound() {
        when(vehicleRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> vehicleService.updateVehicle(1L, vehicleDTO));
    }

    @Test
    void getAllVehicles_shouldReturnList() {
        when(vehicleRepository.findAll()).thenReturn(List.of(vehicle));
        when(vehicleMapper.toDto(vehicle)).thenReturn(vehicleDTO);

        List<VehicleDTO> result = vehicleService.getAllVehicles();

        assertEquals(1, result.size());
    }

    @Test
    void getVehicleById_shouldReturnDTO() {
        when(vehicleRepository.findById(1L)).thenReturn(Optional.of(vehicle));
        when(vehicleMapper.toDto(vehicle)).thenReturn(vehicleDTO);

        VehicleDTO result = vehicleService.getVehicleById(1L);

        assertEquals(vehicleDTO, result);
    }

    @Test
    void getVehicleById_shouldThrowIfNotFound() {
        when(vehicleRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> vehicleService.getVehicleById(1L));
    }

    @Test
    void deleteVehicle_shouldCallRepositoryDelete() {
        vehicleService.deleteVehicle(1L);
        verify(vehicleRepository).deleteById(1L);
    }
}
