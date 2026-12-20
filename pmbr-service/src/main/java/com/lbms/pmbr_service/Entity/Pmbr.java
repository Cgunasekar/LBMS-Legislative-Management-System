package com.lbms.pmbr_service.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="pmbr")
@Data
public class Pmbr {
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private Long id;

public Long getId() {
	return id;
}

public void setId(Long id) {
	this.id = id;
}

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

private String pmbrTitle;

private String memberName;

private String description;

private String status;

}
