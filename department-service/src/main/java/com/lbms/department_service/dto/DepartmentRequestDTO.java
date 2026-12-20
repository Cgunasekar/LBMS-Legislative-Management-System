package com.lbms.department_service.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
public class DepartmentRequestDTO {
	@NotBlank(message = "Department name is required")
private String departmentName;

@NotBlank(message = "Department code is required")
@Size(max = 10, message = "Department code must not exceed 10 characters")
private String departmentCode;

@Size(max = 255, message = "Description must not exceed 255 characters")
private String description;
public String getDepartmentName()
{
	return departmentName;
}
public void setDepartmentName(String departmentName)
{
	this.departmentName=departmentName;
}
public String getDepartmentCode()
{
	return departmentCode;
}
public void setDepartmentCode(String departmentCode)
{
	this.departmentCode=departmentCode;
}
public String getDescription()
{
	return description;
}
public void setDescription(String description)
{
	this.description=description;
}
}
