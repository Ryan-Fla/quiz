package com.example.quiz.controller;

import com.example.quiz.model.Pergunta;
import com.example.quiz.model.Usuario;
import com.example.quiz.service.PerguntaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pergunta")
public class PerguntaController {

    private final PerguntaService perguntaService;

    public PerguntaController(PerguntaService perguntaService) {
        this.perguntaService = perguntaService;
    }

    @PostMapping("/{quizId}")
    public Pergunta adicionarPergunta(@RequestBody Pergunta pergunta, @PathVariable Long quizId){
        return perguntaService.adicionarPergunta(pergunta, quizId);
    }

    @GetMapping("/quiz/{quizId}")
    public List<Pergunta> listarPorQuiz(@PathVariable Long quizId){
    return perguntaService.listarPorQuiz(quizId);
    }
}