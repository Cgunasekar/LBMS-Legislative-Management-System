package com.lbms.table_section_service.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class TableSection {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String sectionName;

	    private String description;

	    private String status;

	    public TableSection() {
	    }

	    public TableSection(Long id, String sectionName, String description, String status) {
	        this.id = id;
	        this.sectionName = sectionName;
	        this.description = description;
	        this.status = status;
	    }

	    public Long getId() {
	        return id;
	    }

	    public void setId(Long id) {
	        this.id = id;
	    }

	    public String getSectionName() {
	        return sectionName;
	    }

	    public void setSectionName(String sectionName) {
	        this.sectionName = sectionName;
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
