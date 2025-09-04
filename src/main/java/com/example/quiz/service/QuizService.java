package com.example.quiz.service;

import com.example.quiz.model.Quiz;
import com.example.quiz.repository.QuizRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class QuizService {

    private final QuizRepository quizRepository;

    public QuizService(QuizRepository quizRepository) {
        this.quizRepository = quizRepository;
    }
    public Quiz criarQuiz(Quiz quiz) {
        if (quiz.getTitulo() == null || quiz.getTitulo().isEmpty()) {
            throw new IllegalArgumentException("O título do quiz é obrigatório.");
        }
        return quizRepository.save(quiz);
    }
    public Optional<Quiz> buscarPorId(Long id){
    return quizRepository.findById(id);
    }
    public List<Quiz> listarTodos(){
    return quizRepository.findAll();
    }
    public void deletar(Long id){
    quizRepository.deleteById(id);
    }
}
