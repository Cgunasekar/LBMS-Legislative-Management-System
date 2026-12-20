package com.lbms.qa_service.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.lbms.qa_service.Entity.QuestionAnswer;
import com.lbms.qa_service.Repository.QuestionAnswerRepository;

@Service
public class QuestionAnswerService {

    private final QuestionAnswerRepository questionAnswerRepository;

    public QuestionAnswerService(QuestionAnswerRepository questionAnswerRepository) {
        this.questionAnswerRepository = questionAnswerRepository;
    }

    public QuestionAnswer saveQuestionAnswer(QuestionAnswer questionAnswer) {
        return questionAnswerRepository.save(questionAnswer);
    }

    public List<QuestionAnswer> getAllQuestionAnswers() {
        return questionAnswerRepository.findAll();
    }

    public Optional<QuestionAnswer> getQuestionAnswerById(Long id) {
        return questionAnswerRepository.findById(id);
    }

    public QuestionAnswer updateQuestionAnswer(Long id, QuestionAnswer questionAnswer) {

        QuestionAnswer existingQuestionAnswer = questionAnswerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Question Answer not found"));

        existingQuestionAnswer.setQuestion(questionAnswer.getQuestion());
        existingQuestionAnswer.setAnswer(questionAnswer.getAnswer());
        existingQuestionAnswer.setMemberName(questionAnswer.getMemberName());
        existingQuestionAnswer.setStatus(questionAnswer.getStatus());

        return questionAnswerRepository.save(existingQuestionAnswer);
    }

    public void deleteQuestionAnswer(Long id) {

        QuestionAnswer existingQuestionAnswer = questionAnswerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Question Answer not found"));

        questionAnswerRepository.delete(existingQuestionAnswer);
    }
}
