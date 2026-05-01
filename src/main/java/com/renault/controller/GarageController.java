package com.renault.controller;

import com.renault.dto.GarageDTO;
import com.renault.model.enums.FuelType;
import com.renault.service.GarageService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/garages/v1")
@RequiredArgsConstructor
public class GarageController {
    private final GarageService garageService;

    @PostMapping
    public ResponseEntity<GarageDTO> createGarage(@Valid @RequestBody GarageDTO garageDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(garageService.createGarage(garageDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<GarageDTO> updateGarage(@PathVariable Long id, @RequestBody @Valid GarageDTO garageDTO) {
        return ResponseEntity.ok(garageService.updateGarage(id, garageDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGarage(@PathVariable Long id) {
        garageService.deleteGarage(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<GarageDTO> getGarageById(@PathVariable Long id) {
        return ResponseEntity.ok(garageService.getGarage(id));
    }

    @GetMapping
    public ResponseEntity<Page<GarageDTO>> getAllGarages(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "name") String sortBy
    ) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return ResponseEntity.ok(garageService.getAllGarages(pageable));
    }

    @GetMapping("/search/fuelType")
    public ResponseEntity<List<GarageDTO>> searchGaragesByFuelType(@RequestParam FuelType fuelType) {
        return ResponseEntity.ok(garageService.searchGaragesByFuelType(fuelType));
    }

    @GetMapping("/search/accessory")
    public ResponseEntity<List<GarageDTO>> searchGaragesByAccessoryName(@RequestParam String accessoryName) {
        return ResponseEntity.ok(garageService.searchGaragesByAccessoryName(accessoryName));
    }
}
