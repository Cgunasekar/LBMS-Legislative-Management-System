package com.lbms.legislative_service.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Legislative {
	  @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String billTitle;
	    private String billNumber;
	    private String description;
	    private String status;
	    public Long getId() {
			return id;
		}
		public void setId(Long id) {
			this.id = id;
		}
		public String getBillTitle() {
			return billTitle;
		}
		public void setBillTitle(String billTitle) {
			this.billTitle = billTitle;
		}
		public String getBillNumber() {
			return billNumber;
		}
		public void setBillNumber(String billNumber) {
			this.billNumber = billNumber;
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
		public Long getDepartmentId() {
			return departmentId;
		}
		public void setDepartmentId(Long departmentId) {
			this.departmentId = departmentId;
		}
		private Long departmentId;
}
