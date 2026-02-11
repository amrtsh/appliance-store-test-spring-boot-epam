package com.epam.rd.autocode.assessment.appliances.mapper;

import com.epam.rd.autocode.assessment.appliances.dto.request.ApplianceRequestDto;
import com.epam.rd.autocode.assessment.appliances.dto.response.ApplianceResponseDto;
import com.epam.rd.autocode.assessment.appliances.dto.response.ManufacturerResponseDto;
import com.epam.rd.autocode.assessment.appliances.model.Appliance;
import com.epam.rd.autocode.assessment.appliances.model.Manufacturer;

public class ApplianceMapper {
    public static Appliance requestToDomain(ApplianceRequestDto applianceRequestDto, Manufacturer manufacturer) {
        return Appliance.builder()
                .name(applianceRequestDto.getName())
                .category(applianceRequestDto.getCategory())
                .model(applianceRequestDto.getModel())
                .manufacturer(manufacturer)
                .powerType(applianceRequestDto.getPowerType())
                .characteristic(applianceRequestDto.getCharacteristic())
                .description(applianceRequestDto.getDescription())
                .power(applianceRequestDto.getPower())
                .price(applianceRequestDto.getPrice())
                .build();
    }

    public static ApplianceResponseDto domainToDto(Appliance appliance) {
        ManufacturerResponseDto manufacturerDto = ManufacturerResponseDto.builder()
                .id(appliance.getManufacturer().getId())
                .name(appliance.getManufacturer().getName())
                .build();


        return ApplianceResponseDto.builder()
                .id(appliance.getId())
                .name(appliance.getName())
                .category(appliance.getCategory())
                .model(appliance.getModel())
                .manufacturer(manufacturerDto)
                .powerType(appliance.getPowerType())
                .characteristic(appliance.getCharacteristic())
                .description(appliance.getDescription())
                .power(appliance.getPower())
                .price(appliance.getPrice())
                .build();
    }
}
