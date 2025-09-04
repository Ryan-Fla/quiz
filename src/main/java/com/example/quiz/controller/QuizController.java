package com.example.quiz.controller;

import com.example.quiz.model.Quiz;
import com.example.quiz.service.QuizService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/quiz")
public class QuizController {

    private final QuizService quizService;

    public QuizController(QuizService quizService) {
        this.quizService = quizService;
    }

    @PostMapping
    public Quiz criarQuiz(@RequestBody Quiz quiz){
       return quizService.criarQuiz(quiz);
    }
    @GetMapping
    public List<Quiz> listarTodos(){
        return quizService.listarTodos();
    }
    @GetMapping("/{id}")
    public Optional<Quiz> buscarPorId(@PathVariable Long id){
        return quizService.buscarPorId(id);
    }
    @DeleteMapping("/{id}")
    public void deletarQuiz(@PathVariable Long id){
        quizService.deletar(id);
    }
}
