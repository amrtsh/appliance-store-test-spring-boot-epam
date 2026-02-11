package com.epam.rd.autocode.assessment.appliances.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ClientRequestDto {
    @NotNull
    Long id;
    @NotNull
    @Size(min = 2, max = 100)
    private String name;
    @NotNull
    @Email
    private String email;
    private String card;
}
