package com.lbms.employee_service.event;

public class EmployeeEvent {
	 private Long employeeId;
	    private String firstName;
	    private String lastName;
	    private String email;
	    private String departmentCode;

	    public EmployeeEvent() {
	    }

	    public EmployeeEvent(Long employeeId, String firstName,
	            String lastName, String email, String departmentCode) {
	        this.employeeId = employeeId;
	        this.firstName = firstName;
	        this.lastName = lastName;
	        this.email = email;
	        this.departmentCode = departmentCode;
	    }

	    public Long getEmployeeId() {
	        return employeeId;
	    }

	    public void setEmployeeId(Long employeeId) {
	        this.employeeId = employeeId;
	    }

	    public String getFirstName() {
	        return firstName;
	    }

	    public void setFirstName(String firstName) {
	        this.firstName = firstName;
	    }

	    public String getLastName() {
	        return lastName;
	    }

	    public void setLastName(String lastName) {
	        this.lastName = lastName;
	    }

	    public String getEmail() {
	        return email;
	    }

	    public void setEmail(String email) {
	        this.email = email;
	    }

	    public String getDepartmentCode() {
	        return departmentCode;
	    }

	    public void setDepartmentCode(String departmentCode) {
	        this.departmentCode = departmentCode;
	    }
}
