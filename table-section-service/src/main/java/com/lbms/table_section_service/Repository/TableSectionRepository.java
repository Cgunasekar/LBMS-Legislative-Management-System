package com.lbms.table_section_service.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lbms.table_section_service.Entity.TableSection;

public interface TableSectionRepository extends JpaRepository<TableSection, Long> {

}
