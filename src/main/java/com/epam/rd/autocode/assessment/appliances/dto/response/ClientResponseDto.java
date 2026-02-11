package com.epam.rd.autocode.assessment.appliances.dto.response;

import com.epam.rd.autocode.assessment.appliances.model.Role;
import lombok.Builder;

@Builder
public record ClientResponseDto(
        Long id,
        String name,
        String email,
        String card,
        Role role
) {
}
