package com.renault.controller;

import com.renault.dto.AccessoryDTO;
import com.renault.service.AccessoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accessories/v1")
@RequiredArgsConstructor
public class AccessoryController {
    private final AccessoryService accessoryService;

    @PostMapping
    public ResponseEntity<AccessoryDTO> addAccessory(@RequestBody @Valid AccessoryDTO accessoryDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(accessoryService.addAccessoryToVehicle(accessoryDTO));
    }

    @GetMapping("/vehicle/{vehicleId}")
    public ResponseEntity<List<AccessoryDTO>> getAccessoryByVehicleId(@PathVariable Long vehicleId) {
        return ResponseEntity.ok(accessoryService.getAccessoriesByVehicle(vehicleId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AccessoryDTO> updateAccessory(@PathVariable Long id, @RequestBody AccessoryDTO accessoryDTO) {
        return ResponseEntity.ok(accessoryService.updateAccessory(id, accessoryDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAccessory(@PathVariable Long id) {
        accessoryService.deleteAccessory(id);
        return ResponseEntity.noContent().build();
    }
}
