package com.epam.rd.autocode.assessment.appliances.mapper;

import com.epam.rd.autocode.assessment.appliances.dto.response.ClientResponseDto;
import com.epam.rd.autocode.assessment.appliances.dto.response.OrderResponseDto;
import com.epam.rd.autocode.assessment.appliances.dto.response.OrderRowResponseDto;
import com.epam.rd.autocode.assessment.appliances.model.Orders;

import java.util.Set;
import java.util.stream.Collectors;

public class OrderMapper {
    public static OrderResponseDto domainToDto(Orders orders) {
        ClientResponseDto clientDto = ClientResponseDto.builder()
                .id(orders.getClient().getId())
                .name(orders.getClient().getName())
                .email(orders.getClient().getEmail())
                .card(orders.getClient().getCard())
                .build();

        Set<OrderRowResponseDto> orderRowDtos = orders.getOrderRowSet().stream()
                .map(orderRow -> OrderRowResponseDto.builder()
                        .id(orderRow.getId())
                        .appliance(ApplianceMapper.domainToDto(orderRow.getAppliance()))
                        .number(orderRow.getNumber())
                        .amount(orderRow.getAmount())
                        .build())
                .collect(Collectors.toSet());

        return OrderResponseDto.builder()
                .id(orders.getId())
                .client(clientDto)
                .orderRows(orderRowDtos)
                .status(orders.getStatus())
                .build();
    }
}