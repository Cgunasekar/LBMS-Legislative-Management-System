package com.lbms.table_section_service.Controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import com.lbms.table_section_service.DTO.TableSectionRequestDTO;
import com.lbms.table_section_service.DTO.TableSectionResponseDTO;
import com.lbms.table_section_service.Entity.TableSection;
import com.lbms.table_section_service.Service.TableSectionService;

@RestController
@RequestMapping("/api/table-sections")
public class TableSectionController {

    private final TableSectionService service;

    public TableSectionController(TableSectionService service) {
        this.service = service;
    }

    // Entity to ResponseDTO
    private TableSectionResponseDTO convertToResponse(TableSection entity) {
        TableSectionResponseDTO dto = new TableSectionResponseDTO();

        dto.setId(entity.getId());
        dto.setSectionName(entity.getSectionName());
        dto.setDescription(entity.getDescription());
        dto.setStatus(entity.getStatus());

        return dto;
    }

    // RequestDTO to Entity
    private TableSection convertToEntity(TableSectionRequestDTO dto) {
        TableSection entity = new TableSection();

        entity.setSectionName(dto.getSectionName());
        entity.setDescription(dto.getDescription());
        entity.setStatus(dto.getStatus());

        return entity;
    }

    @PostMapping
    public TableSectionResponseDTO saveSection(
            @Valid @RequestBody TableSectionRequestDTO dto) {

        TableSection section = convertToEntity(dto);

        return convertToResponse(service.saveSection(section));
    }

    @GetMapping
    public List<TableSectionResponseDTO> getAllSections() {

        return service.getAllSections()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    @GetMapping("/{id}")
    public TableSectionResponseDTO getSectionById(@PathVariable Long id) {

        TableSection section = service.getSectionById(id);

        return convertToResponse(section);
    }
}