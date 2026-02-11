package com.epam.rd.autocode.assessment.appliances.dto.response;

import lombok.Builder;

@Builder
public record ManufacturerResponseDto(
        Long id,
        String name
) {
}
