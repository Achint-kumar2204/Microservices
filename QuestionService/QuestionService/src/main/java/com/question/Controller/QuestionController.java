package com.question.Controller;

import com.question.Entities.Question;
import com.question.Service.QuestionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/question")
public class QuestionController {

    private QuestionService questionService;

    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @PostMapping
    public Question create(@RequestBody Question question){
        return questionService.create(question);
    }

    @GetMapping
    public List<Question> getAll(){
        return questionService.get();
    }

    @GetMapping("/{id}")
    public Question getById(@PathVariable Long id) {
        return questionService.get(id);
    }

    @GetMapping("/quizId/{id}")
    public List<Question> getByQuizId(@PathVariable Long id){
        return questionService.getByQuizId(id);
    }
}
