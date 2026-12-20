package com.lbms.qa_service.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lbms.qa_service.Entity.QuestionAnswer;

public interface QuestionAnswerRepository extends JpaRepository<QuestionAnswer, Long>{

}
