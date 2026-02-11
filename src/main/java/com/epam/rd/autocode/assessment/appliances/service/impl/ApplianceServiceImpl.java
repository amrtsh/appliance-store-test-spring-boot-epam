package com.epam.rd.autocode.assessment.appliances.service.impl;

import com.epam.rd.autocode.assessment.appliances.dto.request.ApplianceRequestDto;
import com.epam.rd.autocode.assessment.appliances.dto.response.ApplianceResponseDto;
import com.epam.rd.autocode.assessment.appliances.mapper.ApplianceMapper;
import com.epam.rd.autocode.assessment.appliances.model.Appliance;
import com.epam.rd.autocode.assessment.appliances.model.Manufacturer;
import com.epam.rd.autocode.assessment.appliances.repository.ApplianceRepository;
import com.epam.rd.autocode.assessment.appliances.service.ApplianceService;
import com.epam.rd.autocode.assessment.appliances.service.ManufacturerService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.context.annotation.ApplicationScope;

import java.util.List;
import java.util.Optional;

import static com.epam.rd.autocode.assessment.appliances.mapper.ApplianceMapper.domainToDto;
import static com.epam.rd.autocode.assessment.appliances.mapper.ApplianceMapper.requestToDomain;

@Service
@ApplicationScope
public class ApplianceServiceImpl implements ApplianceService {
    @Autowired
    private ApplianceRepository applianceRepository;
    @Autowired
    private ManufacturerService manufacturerService;

    @Override
    public List<ApplianceResponseDto> getAllAppliances(@RequestParam(defaultValue = "0") int page,
                                                       @RequestParam(defaultValue = "15") int size,
                                                       @RequestParam(defaultValue = "id") String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).ascending());
        return applianceRepository.findAll(pageable)
                .stream()
                .map(ApplianceMapper::domainToDto)
                .toList();
    }

    @Override
    public Optional<Appliance> getApplianceEntityById(Long id) {
        return applianceRepository.findById(id);
    }

    @Override
    public Optional<ApplianceResponseDto> getApplianceById(Long id) {
        return applianceRepository.findById(id)
                .map(ApplianceMapper::domainToDto);
    }

    @Override
    public void createAppliance(ApplianceRequestDto applianceRequestDto) {
        Manufacturer manufacturer = manufacturerService.getManufacturerEntityById(applianceRequestDto.getManufacturerId());
        Appliance appliance = requestToDomain(applianceRequestDto, manufacturer);
        Appliance savedAppliance = applianceRepository.save(appliance);
        domainToDto(savedAppliance);
    }

    @Override
    public void updateAppliance(Long id, ApplianceRequestDto applianceRequestDto) {
        Appliance existingAppliance = applianceRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Appliance not found"));
        Manufacturer manufacturer = manufacturerService.getManufacturerEntityById(applianceRequestDto.getManufacturerId());

        existingAppliance.setName(applianceRequestDto.getName());
        existingAppliance.setCategory(applianceRequestDto.getCategory());
        existingAppliance.setModel(applianceRequestDto.getModel());
        existingAppliance.setManufacturer(manufacturer);
        existingAppliance.setPowerType(applianceRequestDto.getPowerType());
        existingAppliance.setCharacteristic(applianceRequestDto.getCharacteristic());
        existingAppliance.setDescription(applianceRequestDto.getDescription());
        existingAppliance.setPower(applianceRequestDto.getPower());
        existingAppliance.setPrice(applianceRequestDto.getPrice());

        domainToDto(applianceRepository.save(existingAppliance));
    }

    @Override
    public void deleteAppliance(Long id) {
        applianceRepository.deleteById(id);
    }
}
