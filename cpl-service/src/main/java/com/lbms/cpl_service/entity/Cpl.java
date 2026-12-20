package com.lbms.cpl_service.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Cpl {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private long id;
private String cplName;
private String location;
private String description;
public long getId() {
	return id;
}
public void setId(long id) {
	this.id = id;
}
public String getCplName() {
	return cplName;
}
public void setCplName(String cplName) {
	this.cplName = cplName;
}
public String getLocation() {
	return location;
}
public void setLocation(String location) {
	this.location = location;
}
public String getDescription() {
	return description;
}
public void setDescription(String description) {
	this.description = description;
}
public Long getDepartmentId() {
	return departmentId;
}
public void setDepartmentId(Long departmentId) {
	this.departmentId = departmentId;
}
private Long departmentId;
}
