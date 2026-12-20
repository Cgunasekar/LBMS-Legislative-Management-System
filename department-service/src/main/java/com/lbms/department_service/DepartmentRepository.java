package com.lbms.department_service;

import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<DepartmentEntity, Long> {
	  DepartmentEntity findByDepartmentCode(String departmentCode);
}
