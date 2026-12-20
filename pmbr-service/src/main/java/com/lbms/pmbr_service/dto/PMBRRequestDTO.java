package com.lbms.pmbr_service.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


public class PMBRRequestDTO {
	  @NotBlank(message = "PMBR title is required")
	    private String pmbrTitle;

	    @NotBlank(message = "Member name is required")
	    private String memberName;

	    @Size(max = 255, message = "Description must not exceed 255 characters")
	    private String description;

	    @NotBlank(message = "Status is required")
	    private String status;

	    public String getPmbrTitle() {
	        return pmbrTitle;
	    }

	    public void setPmbrTitle(String pmbrTitle) {
	        this.pmbrTitle = pmbrTitle;
	    }

	    public String getMemberName() {
	        return memberName;
	    }

	    public void setMemberName(String memberName) {
	        this.memberName = memberName;
	    }

	    public String getDescription() {
	        return description;
	    }

	    public void setDescription(String description) {
	        this.description = description;
	    }

	    public String getStatus() {
	        return status;
	    }

	    public void setStatus(String status) {
	        this.status = status;
	    }
}
