package com.epam.rd.autocode.assessment.appliances.dto.request;

import com.epam.rd.autocode.assessment.appliances.model.Category;
import com.epam.rd.autocode.assessment.appliances.model.PowerType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class ApplianceRequestDto {
    @NotNull
    @Size(min = 2, max = 70)
    private String name;
    @NotNull
    @Enumerated(EnumType.STRING)
    private Category category;
    @NotNull
    private String model;
    @NotNull
    public Long manufacturerId;
    @NotNull
    @Enumerated(EnumType.STRING)
    private PowerType powerType;
    @NotNull
    @Size(min = 2, max = 100)
    private String characteristic;
    @NotNull
    @Size(min = 2, max = 100)
    private String description;
    @NotNull
    private Integer power;
    @NotNull
    private BigDecimal price;
}
