package com.epam.rd.autocode.assessment.appliances.dto.response;

import com.epam.rd.autocode.assessment.appliances.model.Category;
import com.epam.rd.autocode.assessment.appliances.model.PowerType;
import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record ApplianceResponseDto(
        Long id,
        String name,
        Category category,
        String model,
        ManufacturerResponseDto manufacturer,
        PowerType powerType,
        String characteristic,
        String description,
        Integer power,
        BigDecimal price
) {
}
