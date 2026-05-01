package com.renault.mapper;

import com.renault.dto.AccessoryDTO;
import com.renault.model.Accessory;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AccessoryMapper {
    @Mapping(source = "id", target = "id")
    @Mapping(source = "vehicle.id", target = "vehicleId")
    AccessoryDTO toDto(Accessory accessory);
    @Mapping(source = "vehicleId", target = "vehicle.id")
    Accessory toEntity(AccessoryDTO accessoryDTO);
}