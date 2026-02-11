package com.epam.rd.autocode.assessment.appliances.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class Employee extends User {
    @NotNull
    @Column(name = "department")
    private String department;

    public Employee(Long id, String name, String email, String password, Role role, String department) {
        super(id, name, email, password, role);
        this.department = department;
    }
}
