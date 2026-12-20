
package com.lbms.qa_service.Controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import com.lbms.qa_service.DTO.QaRequestDTO;
import com.lbms.qa_service.DTO.QaResponseDTO;
import com.lbms.qa_service.Entity.QuestionAnswer;
import com.lbms.qa_service.Service.QuestionAnswerService;

@RestController
@RequestMapping("/question-answer")
public class QuestionAnswerController {

    private final QuestionAnswerService questionAnswerService;

    public QuestionAnswerController(QuestionAnswerService questionAnswerService) {
        this.questionAnswerService = questionAnswerService;
    }

    // Entity to ResponseDTO
    private QaResponseDTO convertToResponse(QuestionAnswer entity) {
        QaResponseDTO dto = new QaResponseDTO();
        dto.setId(entity.getId());
        dto.setQuestion(entity.getQuestion());
        dto.setAnswer(entity.getAnswer());
        dto.setMemberName(entity.getMemberName());
        dto.setStatus(entity.getStatus());
        return dto;
    }

    // RequestDTO to Entity
    private QuestionAnswer convertToEntity(QaRequestDTO dto) {
        QuestionAnswer entity = new QuestionAnswer();
        entity.setQuestion(dto.getQuestion());
        entity.setAnswer(dto.getAnswer());
        entity.setMemberName(dto.getMemberName());
        entity.setStatus(dto.getStatus());
        return entity;
    }

    @PostMapping
    public QaResponseDTO saveQuestionAnswer(
            @Valid @RequestBody QaRequestDTO dto) {

        QuestionAnswer entity = convertToEntity(dto);
        return convertToResponse(
                questionAnswerService.saveQuestionAnswer(entity));
    }

    @GetMapping
    public List<QaResponseDTO> getAllQuestionAnswers() {
        return questionAnswerService.getAllQuestionAnswers()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    @GetMapping("/{id}")
    public QaResponseDTO getQuestionAnswerById(@PathVariable Long id) {
        QuestionAnswer entity = questionAnswerService
                .getQuestionAnswerById(id)
                .orElseThrow(() ->
                        new RuntimeException("Question Answer not found"));

        return convertToResponse(entity);
    }

    @PutMapping("/{id}")
    public QaResponseDTO updateQuestionAnswer(
            @PathVariable Long id,
            @Valid @RequestBody QaRequestDTO dto) {

        QuestionAnswer entity = convertToEntity(dto);

        return convertToResponse(
                questionAnswerService.updateQuestionAnswer(id, entity));
    }

    @DeleteMapping("/{id}")
    public String deleteQuestionAnswer(@PathVariable Long id) {
        questionAnswerService.deleteQuestionAnswer(id);
        return "Question Answer deleted successfully";
    }
}