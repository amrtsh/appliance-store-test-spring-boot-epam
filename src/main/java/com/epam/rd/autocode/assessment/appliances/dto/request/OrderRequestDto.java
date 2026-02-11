package com.epam.rd.autocode.assessment.appliances.dto.request;

import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
public class OrderRequestDto {
    Long id;
    Long clientId;
    Set<OrderRowRequestDto> orderRows;
    String status;
}
