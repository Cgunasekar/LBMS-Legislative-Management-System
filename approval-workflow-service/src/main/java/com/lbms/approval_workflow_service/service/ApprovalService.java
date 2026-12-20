package com.lbms.approval_workflow_service.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.lbms.approval_workflow_service.dto.ApprovalRequestDTO;
import com.lbms.approval_workflow_service.dto.ApprovalResponseDTO;
import com.lbms.approval_workflow_service.entity.ApprovalEntity;
import com.lbms.approval_workflow_service.repository.ApprovalRepository;

@Service
public class ApprovalService {

    private final ApprovalRepository approvalRepository;

    public ApprovalService(ApprovalRepository approvalRepository) {
        this.approvalRepository = approvalRepository;
    }

    public ApprovalResponseDTO createApproval(ApprovalRequestDTO dto) {

        ApprovalEntity approval = new ApprovalEntity();

        approval.setDocumentId(dto.getDocumentId());
        approval.setDocumentType(dto.getDocumentType());
        approval.setAssignedTo(dto.getAssignedTo());
        approval.setDesignation(dto.getDesignation());
        approval.setApprovalStatus(dto.getApprovalStatus());
        approval.setRemarks(dto.getRemarks());

        ApprovalEntity saved = approvalRepository.save(approval);

        return convertToDTO(saved);
    }

    public List<ApprovalResponseDTO> getAllApprovals() {

        return approvalRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public ApprovalResponseDTO getApprovalById(Long id) {

        ApprovalEntity approval = approvalRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Approval not found with id: " + id));

        return convertToDTO(approval);
    }

    public void deleteApproval(Long id) {

        ApprovalEntity approval = approvalRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Approval not found with id: " + id));

        approvalRepository.delete(approval);
    }

    private ApprovalResponseDTO convertToDTO(ApprovalEntity approval) {

        ApprovalResponseDTO dto = new ApprovalResponseDTO();

        dto.setId(approval.getId());
        dto.setDocumentId(approval.getDocumentId());
        dto.setDocumentType(approval.getDocumentType());
        dto.setAssignedTo(approval.getAssignedTo());
        dto.setDesignation(approval.getDesignation());
        dto.setApprovalStatus(approval.getApprovalStatus());
        dto.setRemarks(approval.getRemarks());

        return dto;
    }
}