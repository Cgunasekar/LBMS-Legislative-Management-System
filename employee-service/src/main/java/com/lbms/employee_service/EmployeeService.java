package com.lbms.employee_service;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.lbms.employee_service.dto.EmployeeRequestDTO;
import com.lbms.employee_service.dto.EmployeeResponseDTO;
import com.lbms.employee_service.event.EmployeeEvent;
import com.lbms.employee_service.dto.DepartmentResponseDTO;

import com.lbms.employee_service.EmployeeEventProducer;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final RestTemplate restTemplate;
    private final EmployeeEventProducer employeeEventProducer;

    public EmployeeService(
            EmployeeRepository employeeRepository,
            RestTemplate restTemplate,
            EmployeeEventProducer employeeEventProducer) {

        this.employeeRepository = employeeRepository;
        this.restTemplate = restTemplate;
        this.employeeEventProducer = employeeEventProducer;
    }

    // Get Department Details
    public DepartmentResponseDTO getDepartment(String departmentCode) {

        String url = "http://localhost:8080/departments/code/" + departmentCode;

        return restTemplate.getForObject(
                url,
                DepartmentResponseDTO.class
        );
    }

    // Save employee
    public EmployeeResponseDTO saveEmployee(EmployeeRequestDTO dto) {

        DepartmentResponseDTO department =
                getDepartment(dto.getDepartmentCode());

        EmployeeEntity employee = new EmployeeEntity();

        employee.setFirstName(dto.getFirstName());
        employee.setLastName(dto.getLastName());
        employee.setEmail(dto.getEmail());
        employee.setDepartmentCode(department.getDepartmentCode());

        EmployeeEntity saved = employeeRepository.save(employee);

        // Send employee event to Kafka
        EmployeeEvent event = new EmployeeEvent(
                saved.getId(),
                saved.getFirstName(),
                saved.getLastName(),
                saved.getEmail(),
                saved.getDepartmentCode()
        );

        employeeEventProducer.sendEmployeeEvent(event);

        return convertToDTO(saved);
    }

    // Get all employees
    public List<EmployeeResponseDTO> getAllEmployee() {

        return employeeRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // Get employee by ID
    public EmployeeResponseDTO getById(Long id) {

        EmployeeEntity employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Employee not found with id: " + id));

        return convertToDTO(employee);
    }

    // Update employee
    public EmployeeResponseDTO updateEmployee(
            Long id, EmployeeRequestDTO dto) {

        EmployeeEntity employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Employee not found with id: " + id));

        DepartmentResponseDTO department =
                getDepartment(dto.getDepartmentCode());

        employee.setFirstName(dto.getFirstName());
        employee.setLastName(dto.getLastName());
        employee.setEmail(dto.getEmail());
        employee.setDepartmentCode(department.getDepartmentCode());

        EmployeeEntity updated = employeeRepository.save(employee);

        return convertToDTO(updated);
    }

    // Delete employee
    public void deleteEmployee(Long id) {

        EmployeeEntity employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Employee not found with id: " + id));

        employeeRepository.delete(employee);
    }

    // Convert Entity to Response DTO
    private EmployeeResponseDTO convertToDTO(EmployeeEntity employee) {

        EmployeeResponseDTO dto = new EmployeeResponseDTO();

        dto.setId(employee.getId());
        dto.setFirstName(employee.getFirstName());
        dto.setLastName(employee.getLastName());
        dto.setEmail(employee.getEmail());
        dto.setDepartmentCode(employee.getDepartmentCode());

        return dto;
    }
}