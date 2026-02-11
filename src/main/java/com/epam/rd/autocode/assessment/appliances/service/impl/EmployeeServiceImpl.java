package com.epam.rd.autocode.assessment.appliances.service.impl;

import com.epam.rd.autocode.assessment.appliances.dto.request.auth.EmployeeAuthDto;
import com.epam.rd.autocode.assessment.appliances.dto.response.EmployeeResponseDto;
import com.epam.rd.autocode.assessment.appliances.mapper.EmployeeMapper;
import com.epam.rd.autocode.assessment.appliances.model.Employee;
import com.epam.rd.autocode.assessment.appliances.model.Role;
import com.epam.rd.autocode.assessment.appliances.repository.EmployeeRepository;
import com.epam.rd.autocode.assessment.appliances.service.EmployeeService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.ApplicationScope;

import java.util.List;
import java.util.Optional;

import static com.epam.rd.autocode.assessment.appliances.mapper.EmployeeMapper.domainToDto;

@Service
@ApplicationScope
public class EmployeeServiceImpl implements EmployeeService {
    @Autowired
    private EmployeeRepository employeeRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public List<EmployeeResponseDto> getAllEmployees(int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).ascending());
        List<EmployeeResponseDto> employeeResponseDtos = employeeRepository.findAll(pageable)
                .stream()
                .map(EmployeeMapper::domainToDto)
                .toList();
        return employeeResponseDtos;
    }

    @Override
    public Optional<EmployeeResponseDto> getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .map(EmployeeMapper::domainToDto);
    }

    @Override
    public Optional<EmployeeResponseDto> findEmployeeByEmail(String email) {
        return employeeRepository.findEmployeeByEmail(email)
                .map(EmployeeMapper::domainToDto);
    }

    @Override
    public void registerEmployee(EmployeeAuthDto employeeAuthDto) {
        Employee employee = new Employee();
        employee.setName(employeeAuthDto.getName());
        employee.setEmail(employeeAuthDto.getEmail());
        employee.setPassword(passwordEncoder.encode(employeeAuthDto.getPassword()));
        employee.setRole(Role.CLIENT);
        employee.setDepartment(employeeAuthDto.getDepartment());

        employeeRepository.save(employee);
    }

    @Override
    public EmployeeResponseDto updateEmployee(Long id, EmployeeAuthDto employeeAuthDto) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Employee not found"));
        employee.setName(employeeAuthDto.getName());
        employee.setEmail(employeeAuthDto.getEmail());
        employee.setPassword(employeeAuthDto.getPassword());
        employee.setDepartment(employeeAuthDto.getDepartment());
        employee = employeeRepository.save(employee);
        return domainToDto(employee);
    }

    @Override
    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }
}
