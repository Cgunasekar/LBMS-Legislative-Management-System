
package com.lbms.legislative_service.controller;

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

import com.lbms.legislative_service.dto.LegislativeRequestDTO;
import com.lbms.legislative_service.dto.LegislativeResponseDTO;
import com.lbms.legislative_service.service.LegislativeService;

@RestController
@RequestMapping("/legislative")
public class LegislativeController {

    private final LegislativeService legislativeService;

    public LegislativeController(LegislativeService legislativeService) {
        this.legislativeService = legislativeService;
    }

    @PostMapping
    public LegislativeResponseDTO saveLegislative(
            @Valid @RequestBody LegislativeRequestDTO dto) {
        return legislativeService.saveLegislative(dto);
    }

    @GetMapping
    public List<LegislativeResponseDTO> getAllLegislatives() {
        return legislativeService.getAllLegislatives();
    }

    @GetMapping("/{id}")
    public LegislativeResponseDTO getById(@PathVariable Long id) {
        return legislativeService.getById(id);
    }

    @PutMapping("/{id}")
    public LegislativeResponseDTO updateLegislative(
            @PathVariable Long id,
            @Valid @RequestBody LegislativeRequestDTO dto) {
        return legislativeService.updateLegislative(id, dto);
    }

    @DeleteMapping("/{id}")
    public String deleteLegislative(@PathVariable Long id) {
        legislativeService.deleteLegislative(id);
        return "Legislative deleted successfully";
    }
}