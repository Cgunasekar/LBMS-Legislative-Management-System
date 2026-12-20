package com.lbms.cpl_service.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.lbms.cpl_service.entity.Cpl;
import com.lbms.cpl_service.repository.CplRepository;
import com.lbms.cpl_service.dto.CPLRequestDTO;
import com.lbms.cpl_service.dto.CPLResponseDTO;

@Service
public class CplService {

    private final CplRepository cplRepository;

    public CplService(CplRepository cplRepository) {
        this.cplRepository = cplRepository;
    }

    // Save CPL
    public CPLResponseDTO saveCpl(CPLRequestDTO dto) {

        Cpl cpl = new Cpl();

        cpl.setCplName(dto.getCplName());
        cpl.setLocation(dto.getLocation());
        cpl.setDescription(dto.getDescription());
        cpl.setDepartmentId(dto.getDepartmentId());

        Cpl saved = cplRepository.save(cpl);

        return convertToDTO(saved);
    }

    // Get all CPL
    public List<CPLResponseDTO> getAllCpl() {

        return cplRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // Get CPL by ID
    public CPLResponseDTO getById(Long id) {

        Cpl cpl = cplRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "CPL not found with id: " + id));

        return convertToDTO(cpl);
    }

    // Update CPL
    public CPLResponseDTO updateCpl(Long id, CPLRequestDTO dto) {

        Cpl existingCpl = cplRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "CPL not found with id: " + id));

        existingCpl.setCplName(dto.getCplName());
        existingCpl.setLocation(dto.getLocation());
        existingCpl.setDescription(dto.getDescription());
        existingCpl.setDepartmentId(dto.getDepartmentId());

        Cpl updated = cplRepository.save(existingCpl);

        return convertToDTO(updated);
    }

    // Delete CPL
    public void deleteCpl(Long id) {

        Cpl cpl = cplRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "CPL not found with id: " + id));

        cplRepository.delete(cpl);
    }

    // Entity to Response DTO
    private CPLResponseDTO convertToDTO(Cpl cpl) {

        CPLResponseDTO dto = new CPLResponseDTO();

        dto.setId(cpl.getId());
        dto.setCplName(cpl.getCplName());
        dto.setLocation(cpl.getLocation());
        dto.setDescription(cpl.getDescription());
        dto.setDepartmentId(cpl.getDepartmentId());

        return dto;
    }
}