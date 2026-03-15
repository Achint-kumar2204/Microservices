package com.question.Service;

import com.question.Entities.Question;
import com.question.Repositories.QuestionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionServiceImpl implements QuestionService{

    private QuestionRepository questionRepository;

    public QuestionServiceImpl(QuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }

    @Override
    public Question create(Question question) {
        return questionRepository.save(question);
    }

    @Override
    public List<Question> get() {
        return questionRepository.findAll();
    }

    @Override
    public Question get(Long id) {
        return questionRepository.findById(id).orElseThrow(()->new RuntimeException("Question Not Found!!"));
    }

    @Override
    public List<Question> getByQuizId(Long id) {
        return questionRepository.findByQuizId(id);
    }
}
