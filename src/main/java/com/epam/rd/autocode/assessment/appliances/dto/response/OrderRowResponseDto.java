package com.epam.rd.autocode.assessment.appliances.dto.response;

import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record OrderRowResponseDto(
        Long id,
        ApplianceResponseDto appliance,
        Long number,
        BigDecimal amount
) {
}
