package com.renault.mapper;

import com.renault.dto.OpeningTimeDTO;
import com.renault.model.OpeningTime;
import org.mapstruct.Mapper;

import java.time.DayOfWeek;
import java.util.*;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface OpeningTimeMapper {

    //OpeningTimeDTO toDto(OpeningTime openingTime);
    //OpeningTime toEntity(OpeningTimeDTO openingTimeDTO);

    default Map<DayOfWeek, List<OpeningTimeDTO>> toDTOMap(List<OpeningTime> entities) {
        if (entities == null) return Collections.emptyMap();
        return entities.stream()
                .collect(Collectors.groupingBy(
                        OpeningTime::getDayOfWeek,
                        Collectors.mapping(this::toDTO, Collectors.toList())
                ));
    }

    default List<OpeningTime> toEntityList(Map<DayOfWeek, List<OpeningTimeDTO>> dtoMap) {
        if (dtoMap == null) return Collections.emptyList();
        return dtoMap.entrySet().stream()
                .flatMap(entry -> entry.getValue().stream()
                        .map(dto -> toEntity(dto, entry.getKey()))
                )
                .toList();
    }

    OpeningTimeDTO toDTO(OpeningTime entity);

    OpeningTime toEntity(OpeningTimeDTO dto, DayOfWeek dayOfWeek);
}
