package com.renault.mapper;

import com.renault.dto.GarageDTO;
import com.renault.model.Garage;
import org.mapstruct.*;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring", uses = OpeningTimeMapper.class)
public interface GarageMapper {

    GarageMapper INSTANCE = Mappers.getMapper(GarageMapper.class);

    // Entity → DTO
    @Mapping(target = "openingTimes", source = "openingTimes")
    GarageDTO toDTO(Garage entity);

    // DTO → Entity
    @Mapping(target = "openingTimes", source = "openingTimes")
    @Mapping(target = "vehicles", ignore = true)
    Garage toEntity(GarageDTO dto);

}
