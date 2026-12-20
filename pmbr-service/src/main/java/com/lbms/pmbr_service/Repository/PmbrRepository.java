package com.lbms.pmbr_service.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lbms.pmbr_service.Entity.Pmbr;

public interface PmbrRepository  extends JpaRepository<Pmbr, Long> {

}
