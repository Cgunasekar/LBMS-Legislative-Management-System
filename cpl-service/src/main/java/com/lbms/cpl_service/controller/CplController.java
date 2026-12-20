
package com.lbms.cpl_service.controller;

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

import com.lbms.cpl_service.dto.CPLRequestDTO;
import com.lbms.cpl_service.dto.CPLResponseDTO;
import com.lbms.cpl_service.service.CplService;

@RestController
@RequestMapping("/cpl")
public class CplController {

    private final CplService cplService;

    public CplController(CplService cplService) {
        this.cplService = cplService;
    }

    @PostMapping
    public CPLResponseDTO saveCpl(
            @Valid @RequestBody CPLRequestDTO dto) {
        return cplService.saveCpl(dto);
    }

    @GetMapping
    public List<CPLResponseDTO> getAllCpl() {
        return cplService.getAllCpl();
    }

    @GetMapping("/{id}")
    public CPLResponseDTO getById(@PathVariable Long id) {
        return cplService.getById(id);
    }

    @PutMapping("/{id}")
    public CPLResponseDTO updateCpl(
            @PathVariable Long id,
            @Valid @RequestBody CPLRequestDTO dto) {
        return cplService.updateCpl(id, dto);
    }

    @DeleteMapping("/{id}")
    public String deleteCpl(@PathVariable Long id) {
        cplService.deleteCpl(id);
        return "CPL deleted successfully";
    }
}