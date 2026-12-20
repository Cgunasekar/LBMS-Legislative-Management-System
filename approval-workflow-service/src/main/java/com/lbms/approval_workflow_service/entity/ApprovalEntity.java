package com.lbms.approval_workflow_service.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class ApprovalEntity {
	  @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private Long documentId;
	    private String documentType;
	    private String assignedTo;
	    private String designation;
	    private String approvalStatus;
	    private String remarks;

	    public ApprovalEntity() {

	    }

	    public ApprovalEntity(Long id, Long documentId, String documentType,
	            String assignedTo, String designation,
	            String approvalStatus, String remarks) {
	        super();
	        this.id = id;
	        this.documentId = documentId;
	        this.documentType = documentType;
	        this.assignedTo = assignedTo;
	        this.designation = designation;
	        this.approvalStatus = approvalStatus;
	        this.remarks = remarks;
	    }

	    public Long getId() {
	        return id;
	    }

	    public void setId(Long id) {
	        this.id = id;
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
