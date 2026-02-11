package com.epam.rd.autocode.assessment.appliances.mapper;

import com.epam.rd.autocode.assessment.appliances.dto.request.EmployeeRequestDto;
import com.epam.rd.autocode.assessment.appliances.dto.request.auth.EmployeeAuthDto;
import com.epam.rd.autocode.assessment.appliances.dto.response.EmployeeResponseDto;
import com.epam.rd.autocode.assessment.appliances.model.Employee;

public class EmployeeMapper {
    public static Employee authToDomain(EmployeeAuthDto employeeAuthDto) {
        Employee employee = new Employee();
        employee.setName(employeeAuthDto.getName());
        employee.setEmail(employeeAuthDto.getEmail());
        employee.setPassword(employeeAuthDto.getPassword());
        employee.setDepartment(employeeAuthDto.getDepartment());
        return employee;
    }

    public static Employee requestToDomain(EmployeeRequestDto employeeRequestDto) {
        Employee employee = new Employee();
        employee.setId(employeeRequestDto.getId());
        employee.setName(employeeRequestDto.getName());
        employee.setEmail(employeeRequestDto.getEmail());
        employee.setDepartment(employeeRequestDto.getDepartment());
        return employee;
    }

    public static EmployeeResponseDto domainToDto(Employee employee) {
        return new EmployeeResponseDto(
                employee.getId(),
                employee.getName(),
                employee.getEmail(),
                employee.getDepartment(),
                employee.getRole());
    }
}
