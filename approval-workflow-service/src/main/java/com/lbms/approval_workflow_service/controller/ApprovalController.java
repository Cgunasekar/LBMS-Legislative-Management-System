package com.lbms.approval_workflow_service.controller;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.lbms.approval_workflow_service.dto.ApprovalRequestDTO;
import com.lbms.approval_workflow_service.dto.ApprovalResponseDTO;
import com.lbms.approval_workflow_service.service.ApprovalService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/approvals")
public class ApprovalController {
	private final ApprovalService approvalService;

    public ApprovalController(ApprovalService approvalService) {
        this.approvalService = approvalService;
    }

    @PostMapping
    public ApprovalResponseDTO createApproval(
            @Valid @RequestBody ApprovalRequestDTO dto) {

        return approvalService.createApproval(dto);
    }

    @GetMapping
    public List<ApprovalResponseDTO> getAllApprovals() {

        return approvalService.getAllApprovals();
    }

    @GetMapping("/{id}")
    public ApprovalResponseDTO getApprovalById(@PathVariable Long id) {

        return approvalService.getApprovalById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteApproval(@PathVariable Long id) {

        approvalService.deleteApproval(id);
    }
}
