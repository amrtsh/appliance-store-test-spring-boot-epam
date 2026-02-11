package com.epam.rd.autocode.assessment.appliances.service;

import com.epam.rd.autocode.assessment.appliances.dto.request.auth.EmployeeAuthDto;
import com.epam.rd.autocode.assessment.appliances.dto.response.EmployeeResponseDto;

import java.util.List;
import java.util.Optional;

public interface EmployeeService {
    List<EmployeeResponseDto> getAllEmployees(int page, int size, String sortBy);

    Optional<EmployeeResponseDto> getEmployeeById(Long id);

    Optional<EmployeeResponseDto> findEmployeeByEmail(String email);

    void registerEmployee(EmployeeAuthDto employeeAuthDto);

    EmployeeResponseDto updateEmployee(Long id, EmployeeAuthDto employeeAuthDto);

    void deleteEmployee(Long id);
}
