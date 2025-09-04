package com.example.quiz.service;

import com.example.quiz.model.Alternativa;
import com.example.quiz.model.Pergunta;
import com.example.quiz.model.Quiz;
import com.example.quiz.repository.AlternativaRepository;
import com.example.quiz.repository.PerguntaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlternativaService {

    private final AlternativaRepository alternativaRepository;
    private final PerguntaRepository perguntaRepository;

    public AlternativaService(AlternativaRepository alternativaRepository, PerguntaRepository perguntaRepository) {
        this.alternativaRepository = alternativaRepository;
        this.perguntaRepository = perguntaRepository;
    }

    public Alternativa adicionarAlternativa(Alternativa alternativa, Long perguntaId){
        Pergunta adicionar = perguntaRepository.findById(perguntaId)
                .orElseThrow(() -> new RuntimeException("pergunta não encontrado"));

        alternativa.setPergunta(adicionar);
        return alternativaRepository.save(alternativa);
    }
    public List<Alternativa> listarPorPergunta(){
        return alternativaRepository.findAll();
    }
    public void deletarAlternativa(Long id){
    alternativaRepository.deleteById(id);
    }
}
