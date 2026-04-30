package com.renault.mapper;

import com.renault.dto.VehicleDTO;
import com.renault.model.Vehicle;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface VehicleMapper {
    @Mapping(source = "id", target = "id")
    @Mapping(source = "garage.id", target = "garageId")
    VehicleDTO toDto(Vehicle vehicle);
    @Mapping(source = "garageId", target = "garage.id")
    Vehicle toEntity(VehicleDTO vehicleDTO);
}
