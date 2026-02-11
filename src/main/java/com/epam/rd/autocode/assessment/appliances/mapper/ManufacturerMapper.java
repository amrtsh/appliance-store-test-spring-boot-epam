package com.epam.rd.autocode.assessment.appliances.mapper;

import com.epam.rd.autocode.assessment.appliances.dto.request.ManufacturerRequestDto;
import com.epam.rd.autocode.assessment.appliances.dto.response.ManufacturerResponseDto;
import com.epam.rd.autocode.assessment.appliances.model.Manufacturer;

public class ManufacturerMapper {
    public static Manufacturer requestToDomain(ManufacturerRequestDto manufacturerRequestDto) {
        return Manufacturer.builder()
                .name(manufacturerRequestDto.getName())
                .build();
    }

    public static ManufacturerResponseDto domainToDto(Manufacturer manufacturer) {
        return ManufacturerResponseDto.builder()
                .id(manufacturer.getId())
                .name(manufacturer.getName())
                .build();
    }
}
