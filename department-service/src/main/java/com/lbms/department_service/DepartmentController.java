package com.lbms.department_service;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import com.lbms.department_service.dto.DepartmentRequestDTO;
import com.lbms.department_service.dto.DepartmentResponseDTO;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    // Save department
    @PostMapping
    public DepartmentResponseDTO saveDepartment(
            @Valid @RequestBody DepartmentRequestDTO dto) {
        return departmentService.saveDepartment(dto);
    }

    // Get all departments
    @GetMapping
    public List<DepartmentResponseDTO> getAllDepartments() {
        return departmentService.getAllDepartments();
    }

    // Get department by ID
    @GetMapping("/{id}")
    public DepartmentResponseDTO getById(@PathVariable Long id) {
        return departmentService.getById(id);
    }
    @GetMapping("/code/{departmentCode}")
    public DepartmentResponseDTO getByDepartmentCode(
            @PathVariable String departmentCode) {
        return departmentService.getByDepartmentCode(departmentCode);
    }

    // Update department
    @PutMapping("/{id}")
    public DepartmentResponseDTO updateDepartment(
            @PathVariable Long id,
            @Valid @RequestBody DepartmentRequestDTO dto) {
        return departmentService.updateDepartment(id, dto);
    }

    // Delete department
    @DeleteMapping("/{id}")
    public String deleteDepartment(@PathVariable Long id) {
        departmentService.deleteDepartmentEntity(id);
        return "Department deleted successfully";
    }
}
