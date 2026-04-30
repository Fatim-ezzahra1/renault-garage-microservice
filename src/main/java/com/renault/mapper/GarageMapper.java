package com.renault.mapper;

import com.renault.dto.GarageDTO;
import com.renault.model.Garage;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface GarageMapper {
    GarageDTO toDto(Garage garage);
    Garage toEntity(GarageDTO garageDTO);
}
