package com.quiz.Controlers;


import com.quiz.Entities.Quiz;
import com.quiz.Service.QuizService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/quiz")
public class QuizController {

    private QuizService quizService;

    public QuizController(QuizService quizService) {
        this.quizService = quizService;
    }

    //create
    @PostMapping
    public Quiz create(@RequestBody Quiz quiz){
        return quizService.add(quiz);
    }

    //get all
    @GetMapping
    public List<Quiz> getAll(){
        return quizService.get();
    }

    //get by id
    @GetMapping("/{id}")
    public Quiz getById(@PathVariable Long id) {
        return quizService.get(id);
    }



}
