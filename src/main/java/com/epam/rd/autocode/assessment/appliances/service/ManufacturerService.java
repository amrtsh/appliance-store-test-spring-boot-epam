package com.epam.rd.autocode.assessment.appliances.service;

import com.epam.rd.autocode.assessment.appliances.dto.request.ManufacturerRequestDto;
import com.epam.rd.autocode.assessment.appliances.dto.response.ManufacturerResponseDto;
import com.epam.rd.autocode.assessment.appliances.model.Manufacturer;

import java.util.List;
import java.util.Optional;

public interface ManufacturerService {
    List<ManufacturerResponseDto> getAllManufacturers(int page, int size, String sortBy);

    Optional<ManufacturerResponseDto> getManufacturerById(Long id);

    Manufacturer getManufacturerEntityById(Long id);

    ManufacturerResponseDto createManufacturer(ManufacturerRequestDto manufacturerRequestDto);

    ManufacturerResponseDto updateManufacturer(Long id, ManufacturerRequestDto manufacturerRequestDto);

    Manufacturer updateManufacturerEntityById(Long id, ManufacturerRequestDto manufacturerRequestDto);

    void deleteManufacturer(Long id);
}
