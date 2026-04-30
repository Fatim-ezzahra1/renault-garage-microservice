package com.renault.mapper;

import com.renault.dto.OpeningTimeDTO;
import com.renault.model.OpeningTime;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OpeningTimeMapper {

    OpeningTimeDTO toDto(OpeningTime openingTime);
    OpeningTime toEntity(OpeningTimeDTO openingTimeDTO);
}
