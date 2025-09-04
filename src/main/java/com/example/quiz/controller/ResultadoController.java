package com.example.quiz.controller;

import com.example.quiz.model.Resultado;
import com.example.quiz.service.ResultadoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/resultado")
public class ResultadoController {

    private final ResultadoService resultadoService;

    public ResultadoController(ResultadoService resultadoService) {
        this.resultadoService = resultadoService;
    }

    @PostMapping
    public Resultado salvarResultado(@RequestBody Resultado resultado){
        return resultadoService.salvarResultado(resultado);
    }

    @GetMapping("/usuario/{usuarioId}")
    public List<Resultado> listarPorUsuario(@PathVariable Long usuarioId){
    return resultadoService.listarPorUsuario(usuarioId);
    }

    @GetMapping("/ranking")
    public List<Resultado> ranking(){
        return resultadoService.rankingGeral();
    }
}
