package com.lbms.pmbr_service.Controller;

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

import com.lbms.pmbr_service.Entity.Pmbr;
import com.lbms.pmbr_service.Service.PMBRService;
import com.lbms.pmbr_service.dto.PMBRRequestDTO;
import com.lbms.pmbr_service.dto.PMBRResponseDTO;

@RestController
@RequestMapping("/pmbr")
public class PMBRController {

    private final PMBRService pmbrService;

    public PMBRController(PMBRService pmbrService) {
        this.pmbrService = pmbrService;
    }

    @PostMapping
    public PMBRResponseDTO savePmbr(
            @Valid @RequestBody PMBRRequestDTO dto) {
        return pmbrService.savePmbr(dto);
    }

    @GetMapping
    public List<PMBRResponseDTO> getAllPmbr() {
        return pmbrService.getAllPmbr();
    }

    @GetMapping("/{id}")
    public PMBRResponseDTO getPmbrById(@PathVariable Long id) {
        return pmbrService.getPmbrById(id);
    }

    @PutMapping("/{id}")
    public PMBRResponseDTO updatePmbr(
            @PathVariable Long id,
            @Valid @RequestBody PMBRRequestDTO dto) {
        return pmbrService.updatePmbr(id, dto);
    }

    @DeleteMapping("/{id}")
    public String deletePmbr(@PathVariable Long id) {
        pmbrService.deletePmbr(id);
        return "PMBR deleted successfully";
    }
}