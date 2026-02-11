package com.epam.rd.autocode.assessment.appliances.dto.response;

import com.epam.rd.autocode.assessment.appliances.model.Role;
import lombok.Builder;

@Builder
public record EmployeeResponseDto(
        Long id,
        String name,
        String email,
        String department,
        Role role
) {
}
