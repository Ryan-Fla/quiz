package com.example.quiz.config;


import com.example.quiz.model.*;
import com.example.quiz.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner initDatabase(
            UsuarioRepository usuarioRepository,
            QuizRepository quizRepository,
            PerguntaRepository perguntaRepository,
            AlternativaRepository alternativaRepository,
            ResultadoRepository resultadoRepository
    ) {
        return args -> {
            if (usuarioRepository.count() == 0) {

                // Criando usuários
                Usuario user1 = new Usuario();
                user1.setNome("João");
                user1.setEmail("joao@email.com");

                Usuario user2 = new Usuario();
                user2.setNome("Maria");
                user2.setEmail("maria@email.com");

                usuarioRepository.saveAll(Arrays.asList(user1, user2));

                // Criando quiz
                Quiz quiz = new Quiz();
                quiz.setTitulo("Quiz de Java");
                quiz.setDescricao("Teste seus conhecimentos em Java!");
                quizRepository.save(quiz);

                // Criando pergunta
                Pergunta pergunta = new Pergunta();
                pergunta.setEnunciado("Qual a palavra-chave para herança em Java?");
                pergunta.setQuiz(quiz);
                perguntaRepository.save(pergunta);

                // Criando alternativas
                Alternativa alt1 = new Alternativa();
                alt1.setTexto("extends");
                alt1.setCorreta(true);
                alt1.setPergunta(pergunta);

                Alternativa alt2 = new Alternativa();
                alt2.setTexto("implements");
                alt2.setCorreta(false);
                alt2.setPergunta(pergunta);

                Alternativa alt3 = new Alternativa();
                alt3.setTexto("inherit");
                alt3.setCorreta(false);
                alt3.setPergunta(pergunta);

                alternativaRepository.saveAll(Arrays.asList(alt1, alt2, alt3));

                // Criando resultado
                Resultado resultado = new Resultado();
                resultado.setPontuacao(10);
                resultado.setUsuario(user1);
                resultado.setQuiz(quiz);

                resultadoRepository.save(resultado);

                System.out.println("✅ Dados iniciais inseridos com sucesso!");
            }
        };
    }
}
