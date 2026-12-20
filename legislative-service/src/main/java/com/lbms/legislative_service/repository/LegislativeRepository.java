package com.lbms.legislative_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lbms.legislative_service.entity.Legislative;

public interface LegislativeRepository extends JpaRepository<Legislative, Long>{

}
