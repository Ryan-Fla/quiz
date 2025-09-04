package com.example.quiz.repository;

import com.example.quiz.model.Quiz;
import com.example.quiz.model.Resultado;
import com.example.quiz.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ResultadoRepository extends JpaRepository<Resultado, Long> {
    List<Resultado> findByUsuario(Usuario usuario);

     List<Resultado> findByQuiz(Quiz quiz);

     Optional<Resultado> findByUsuarioAndQuiz(Usuario usuario, Quiz quiz);
}
