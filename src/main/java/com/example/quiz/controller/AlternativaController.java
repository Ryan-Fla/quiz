package com.example.quiz.controller;

import com.example.quiz.model.Alternativa;
import com.example.quiz.model.Pergunta;
import com.example.quiz.service.AlternativaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/alternativa")
public class AlternativaController {

    private final AlternativaService alternativaService;

    public AlternativaController(AlternativaService alternativaService) {
        this.alternativaService = alternativaService;
    }

    @PostMapping("/{perguntaId}")
    public Alternativa adicionarAlternativa(@RequestBody Alternativa alternativa, @PathVariable Long perguntaId) {
        return alternativaService.adicionarAlternativa(alternativa, perguntaId);
    }
    @GetMapping("/pergunta/{perguntaId}")
    public List<Alternativa> listarPorPergunta(@PathVariable Long perguntaId){
        return alternativaService.listarPorPergunta();
    }
}
