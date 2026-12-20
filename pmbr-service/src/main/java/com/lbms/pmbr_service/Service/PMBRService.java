package com.lbms.pmbr_service.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.lbms.pmbr_service.Entity.Pmbr;
import com.lbms.pmbr_service.Repository.PmbrRepository;
import com.lbms.pmbr_service.dto.PMBRRequestDTO;
import com.lbms.pmbr_service.dto.PMBRResponseDTO;

@Service
public class PMBRService {

    private final PmbrRepository pmbrRepository;

    public PMBRService(PmbrRepository pmbrRepository) {
        this.pmbrRepository = pmbrRepository;
    }

    // Save PMBR
    public PMBRResponseDTO savePmbr(PMBRRequestDTO dto) {

        Pmbr pmbr = new Pmbr();

        pmbr.setPmbrTitle(dto.getPmbrTitle());
        pmbr.setMemberName(dto.getMemberName());
        pmbr.setDescription(dto.getDescription());
        pmbr.setStatus(dto.getStatus());

        Pmbr saved = pmbrRepository.save(pmbr);

        return convertToDTO(saved);
    }

    // Get all PMBR
    public List<PMBRResponseDTO> getAllPmbr() {

        return pmbrRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // Get PMBR by ID
    public PMBRResponseDTO getPmbrById(Long id) {

        Pmbr pmbr = pmbrRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "PMBR not found with id: " + id));

        return convertToDTO(pmbr);
    }

    // Update PMBR
    public PMBRResponseDTO updatePmbr(Long id, PMBRRequestDTO dto) {

        Pmbr existingPmbr = pmbrRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "PMBR not found with id: " + id));

        existingPmbr.setPmbrTitle(dto.getPmbrTitle());
        existingPmbr.setMemberName(dto.getMemberName());
        existingPmbr.setDescription(dto.getDescription());
        existingPmbr.setStatus(dto.getStatus());

        Pmbr updated = pmbrRepository.save(existingPmbr);

        return convertToDTO(updated);
    }

    // Delete PMBR
    public void deletePmbr(Long id) {

        Pmbr existingPmbr = pmbrRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "PMBR not found with id: " + id));

        pmbrRepository.delete(existingPmbr);
    }

    // Entity to Response DTO
    private PMBRResponseDTO convertToDTO(Pmbr pmbr) {

        PMBRResponseDTO dto = new PMBRResponseDTO();

        dto.setId(pmbr.getId());
        dto.setPmbrTitle(pmbr.getPmbrTitle());
        dto.setMemberName(pmbr.getMemberName());
        dto.setDescription(pmbr.getDescription());
        dto.setStatus(pmbr.getStatus());

        return dto;
    }
}