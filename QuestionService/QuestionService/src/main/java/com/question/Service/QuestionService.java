package com.question.Service;

import com.question.Entities.Question;

import java.util.List;

public interface QuestionService {

    Question create(Question question);

    List<Question> get();

    Question get(Long id);

    List<Question> getByQuizId(Long id);
}
