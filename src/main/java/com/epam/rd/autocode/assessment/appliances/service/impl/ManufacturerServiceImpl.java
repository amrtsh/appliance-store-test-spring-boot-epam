package com.epam.rd.autocode.assessment.appliances.service.impl;

import com.epam.rd.autocode.assessment.appliances.dto.request.ManufacturerRequestDto;
import com.epam.rd.autocode.assessment.appliances.dto.response.ManufacturerResponseDto;
import com.epam.rd.autocode.assessment.appliances.mapper.ManufacturerMapper;
import com.epam.rd.autocode.assessment.appliances.model.Manufacturer;
import com.epam.rd.autocode.assessment.appliances.repository.ManufacturerRepository;
import com.epam.rd.autocode.assessment.appliances.service.ManufacturerService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.ApplicationScope;

import java.util.List;
import java.util.Optional;

import static com.epam.rd.autocode.assessment.appliances.mapper.ManufacturerMapper.domainToDto;
import static com.epam.rd.autocode.assessment.appliances.mapper.ManufacturerMapper.requestToDomain;

@Service
@ApplicationScope
public class ManufacturerServiceImpl implements ManufacturerService {
    @Autowired
    private ManufacturerRepository manufacturerRepository;

    @Override
    public List<ManufacturerResponseDto> getAllManufacturers(int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).ascending());
        List<ManufacturerResponseDto> manufacturerResponseDtos = manufacturerRepository.findAll(pageable)
                .stream()
                .map(ManufacturerMapper::domainToDto)
                .toList();
        return manufacturerResponseDtos;
    }

    @Override
    public Optional<ManufacturerResponseDto> getManufacturerById(Long id) {
        return manufacturerRepository.findById(id)
                .map(ManufacturerMapper::domainToDto);
    }

    @Override
    public Manufacturer getManufacturerEntityById(Long id) {
        return manufacturerRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Manufacturer not found"));
    }

    @Override
    public ManufacturerResponseDto createManufacturer(ManufacturerRequestDto manufacturerRequestDto) {
        Manufacturer manufacturer = requestToDomain(manufacturerRequestDto);
        Manufacturer savedManufacturer = manufacturerRepository.save(manufacturer);
        return domainToDto(savedManufacturer);
    }

    @Override
    public ManufacturerResponseDto updateManufacturer(Long id, ManufacturerRequestDto manufacturerRequestDto) {
        Manufacturer savedManufacturer = requestToDomain(manufacturerRequestDto);
        return domainToDto(manufacturerRepository.save(savedManufacturer));
    }

    @Override
    public Manufacturer updateManufacturerEntityById(Long id, ManufacturerRequestDto manufacturerRequestDto) {
        Manufacturer existingManufacturer = manufacturerRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Manufacturer not found with id: " + id));

        existingManufacturer.setName(manufacturerRequestDto.getName());

        return manufacturerRepository.save(existingManufacturer);
    }

    @Override
    public void deleteManufacturer(Long id) {
        manufacturerRepository.deleteById(id);
    }
}
