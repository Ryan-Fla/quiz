package com.example.quiz.service;

import com.example.quiz.model.Resultado;
import com.example.quiz.model.Usuario;
import com.example.quiz.repository.ResultadoRepository;
import com.example.quiz.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResultadoService {

    private final ResultadoRepository resultadoRepository;
    private final UsuarioRepository usuarioRepository;

    public ResultadoService(ResultadoRepository resultadoRepository, UsuarioRepository usuarioRepository) {
        this.resultadoRepository = resultadoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public Resultado salvarResultado(Resultado resultado){
    return resultadoRepository.save(resultado);
    }
    public List<Resultado> listarPorUsuario(Long usuarioId){
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
        return resultadoRepository.findByUsuario(usuario);
    }
    public List<Resultado> rankingGeral(){
    return resultadoRepository.findAll();
    }
}
