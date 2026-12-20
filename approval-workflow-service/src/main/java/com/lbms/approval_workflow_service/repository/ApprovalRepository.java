package com.lbms.approval_workflow_service.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.lbms.approval_workflow_service.entity.ApprovalEntity;
public interface ApprovalRepository extends JpaRepository<ApprovalEntity, Long> {

}
