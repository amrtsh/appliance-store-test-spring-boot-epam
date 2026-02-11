package com.epam.rd.autocode.assessment.appliances.mapper;

import com.epam.rd.autocode.assessment.appliances.dto.request.OrderRowRequestDto;
import com.epam.rd.autocode.assessment.appliances.dto.response.OrderRowResponseDto;
import com.epam.rd.autocode.assessment.appliances.model.Appliance;
import com.epam.rd.autocode.assessment.appliances.model.OrderRow;

public class OrderRowMapper {
    public static OrderRow requestToDomain(OrderRowRequestDto orderRequestDto, Appliance appliance) {
        return OrderRow.builder()
                .appliance(appliance)
                .number(orderRequestDto.getNumber())
                .amount(orderRequestDto.getAmount())
                .build();
    }

    public static OrderRowResponseDto domainToDto(OrderRow orderRow) {
        return OrderRowResponseDto.builder()
                .id(orderRow.getId())
                .appliance(ApplianceMapper.domainToDto(orderRow.getAppliance()))
                .number(orderRow.getNumber())
                .amount(orderRow.getAmount())
                .build();
    }
}
