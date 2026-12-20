
package com.lbms.legislative_service.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.lbms.legislative_service.entity.Legislative;
import com.lbms.legislative_service.repository.LegislativeRepository;
import com.lbms.legislative_service.dto.LegislativeRequestDTO;
import com.lbms.legislative_service.dto.LegislativeResponseDTO;
import org.springframework.web.client.RestTemplate;
@Service
public class LegislativeService {

    private final LegislativeRepository legislativeRepository;
    private final RestTemplate restTemplate;
    public LegislativeService(
            LegislativeRepository legislativeRepository,
            RestTemplate restTemplate) {

        this.legislativeRepository = legislativeRepository;
        this.restTemplate = restTemplate;
    }
    private void validateDepartment(Long departmentId) {

        String url = "http://localhost:8080/departments/" + departmentId;

        restTemplate.getForObject(url, Object.class);
    }
    // Save Legislative

public LegislativeResponseDTO saveLegislative(LegislativeRequestDTO dto) {

    // Validate Department using RestTemplate
    validateDepartment(dto.getDepartmentId());

    Legislative legislative = new Legislative();

    legislative.setBillTitle(dto.getBillTitle());
    legislative.setBillNumber(dto.getBillNumber());
    legislative.setDescription(dto.getDescription());
    legislative.setStatus(dto.getStatus());
    legislative.setDepartmentId(dto.getDepartmentId());

    Legislative saved = legislativeRepository.save(legislative);

    return convertToDTO(saved);
}

    // Get all Legislatives
    public List<LegislativeResponseDTO> getAllLegislatives() {

        return legislativeRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // Get by ID
    public LegislativeResponseDTO getById(Long id) {

        Legislative legislative = legislativeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Legislative not found with id: " + id));

        return convertToDTO(legislative);
    }

    // Update Legislative
    public LegislativeResponseDTO updateLegislative(
            Long id, LegislativeRequestDTO dto) {
    	 validateDepartment(dto.getDepartmentId());
        Legislative existing = legislativeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Legislative not found with id: " + id));

        existing.setBillTitle(dto.getBillTitle());
        existing.setBillNumber(dto.getBillNumber());
        existing.setDescription(dto.getDescription());
        existing.setStatus(dto.getStatus());
        existing.setDepartmentId(dto.getDepartmentId());

        Legislative updated = legislativeRepository.save(existing);

        return convertToDTO(updated);
    }

    // Delete Legislative
    public void deleteLegislative(Long id) {

        Legislative legislative = legislativeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Legislative not found with id: " + id));

        legislativeRepository.delete(legislative);
    }

    // Entity to Response DTO
    private LegislativeResponseDTO convertToDTO(Legislative legislative) {

        LegislativeResponseDTO dto = new LegislativeResponseDTO();

        dto.setId(legislative.getId());
        dto.setBillTitle(legislative.getBillTitle());
        dto.setBillNumber(legislative.getBillNumber());
        dto.setDescription(legislative.getDescription());
        dto.setStatus(legislative.getStatus());
        dto.setDepartmentId(legislative.getDepartmentId());

        return dto;
    }
}