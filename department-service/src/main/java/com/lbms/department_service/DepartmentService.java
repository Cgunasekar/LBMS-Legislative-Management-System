
package com.lbms.department_service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.lbms.department_service.dto.DepartmentRequestDTO;
import com.lbms.department_service.dto.DepartmentResponseDTO;

@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    // Save department
    public DepartmentResponseDTO saveDepartment(DepartmentRequestDTO dto) {

        DepartmentEntity department = new DepartmentEntity();

        department.setDepartmentName(dto.getDepartmentName());
        department.setDepartmentCode(dto.getDepartmentCode());
        department.setDescription(dto.getDescription());

        DepartmentEntity saved = departmentRepository.save(department);

        return convertToDTO(saved);
    }

    // Get all departments
    public List<DepartmentResponseDTO> getAllDepartments() {

        return departmentRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // Get department by ID
    public DepartmentResponseDTO getById(Long id) {

        DepartmentEntity department = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Department not found with id: " + id));

        return convertToDTO(department);
    }
    // Get department by department code
    public DepartmentResponseDTO getByDepartmentCode(String departmentCode) {

        DepartmentEntity department =
                departmentRepository.findByDepartmentCode(departmentCode);

        if (department == null) {
            throw new RuntimeException(
                    "Department not found with code: " + departmentCode);
        }

        return convertToDTO(department);
    }
    // Update department
    public DepartmentResponseDTO updateDepartment(
            Long id, DepartmentRequestDTO dto) {

        DepartmentEntity department = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Department not found with id: " + id));

        department.setDepartmentName(dto.getDepartmentName());
        department.setDepartmentCode(dto.getDepartmentCode());
        department.setDescription(dto.getDescription());

        DepartmentEntity updated = departmentRepository.save(department);

        return convertToDTO(updated);
    }

    // Delete department
    public void deleteDepartmentEntity(Long id) {

        DepartmentEntity department = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Department not found with id: " + id));

        departmentRepository.delete(department);
    }

    // Convert Entity to Response DTO
    private DepartmentResponseDTO convertToDTO(DepartmentEntity department) {

        DepartmentResponseDTO dto = new DepartmentResponseDTO();

        dto.setId(department.getId());
        dto.setDepartmentName(department.getDepartmentName());
        dto.setDepartmentCode(department.getDepartmentCode());
        dto.setDescription(department.getDescription());

        return dto;
    }
}