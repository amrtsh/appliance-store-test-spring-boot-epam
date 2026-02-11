package com.epam.rd.autocode.assessment.appliances.dto.response;

import com.epam.rd.autocode.assessment.appliances.model.Orders;
import lombok.Builder;

import java.util.Set;

@Builder
public record OrderResponseDto(
        Long id,
        EmployeeResponseDto employee,
        ClientResponseDto client,
        Set<OrderRowResponseDto> orderRows,
        Orders.Status status
) {
}
