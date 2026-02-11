package com.epam.rd.autocode.assessment.appliances.service;

import com.epam.rd.autocode.assessment.appliances.dto.request.ApplianceRequestDto;
import com.epam.rd.autocode.assessment.appliances.dto.response.ApplianceResponseDto;
import com.epam.rd.autocode.assessment.appliances.model.Appliance;
import com.epam.rd.autocode.assessment.appliances.model.Manufacturer;

import java.util.List;
import java.util.Optional;

public interface ApplianceService {
    List<ApplianceResponseDto> getAllAppliances(int page, int size, String sortBy);

    Optional<Appliance> getApplianceEntityById(Long id);

    Optional<ApplianceResponseDto> getApplianceById(Long id);

    void createAppliance(ApplianceRequestDto applianceRequestDto);

    void updateAppliance(Long id, ApplianceRequestDto applianceRequestDto);

    void deleteAppliance(Long id);
}
