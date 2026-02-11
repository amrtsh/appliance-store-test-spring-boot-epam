package com.epam.rd.autocode.assessment.appliances.dto.request;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class OrderRowRequestDto {
    Long applianceId;
    Long number;
    BigDecimal amount;
}