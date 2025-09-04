package com.example.quiz.service;

import com.example.quiz.model.Pergunta;
import com.example.quiz.model.Quiz;
import com.example.quiz.repository.PerguntaRepository;
import com.example.quiz.repository.QuizRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PerguntaService {

    private final PerguntaRepository perguntaRepository;
    private final QuizRepository quizRepository;

    public PerguntaService(PerguntaRepository perguntaRepository, QuizRepository quizRepository) {
        this.perguntaRepository = perguntaRepository;
        this.quizRepository = quizRepository;
    }
    public Pergunta adicionarPergunta(Pergunta pergunta, Long quizId){
        Quiz quiz = quizRepository.findById(quizId)
                .orElseThrow(() -> new RuntimeException("Quiz não encontrado"));

        pergunta.setQuiz(quiz);
        return perguntaRepository.save(pergunta);
    }
    public List<Pergunta> listarPorQuiz(Long quizId){
        return perguntaRepository.findByQuizId(quizId);
    }
    public void deletarPergunta(Long id){
        perguntaRepository.deleteById(id);
    }
}
