package com.lbms.approval_workflow_service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ApprovalRequestDTO {
	 @NotNull(message = "Document ID is required")
    private Long documentId;
	 @NotBlank(message = "Document type is required")
    private String documentType;
	 @NotBlank(message = "Assigned To is required")
    private String assignedTo;
	   @NotBlank(message = "Designation is required")
    private String designation;
	    @NotBlank(message = "Approval Status is required")
    private String approvalStatus;
    private String remarks;

    public ApprovalRequestDTO() {
    }

    public Long getDocumentId() {
        return documentId;
    }

    public void setDocumentId(Long documentId) {
        this.documentId = documentId;
    }

    public String getDocumentType() {
        return documentType;
    }

    public void setDocumentType(String documentType) {
        this.documentType = documentType;
    }

    public String getAssignedTo() {
        return assignedTo;
    }

    public void setAssignedTo(String assignedTo) {
        this.assignedTo = assignedTo;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getApprovalStatus() {
        return approvalStatus;
    }

    public void setApprovalStatus(String approvalStatus) {
        this.approvalStatus = approvalStatus;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

}
