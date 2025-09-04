package com.example.quiz.service;

import com.example.quiz.model.Usuario;
import com.example.quiz.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }
    public Usuario cadastrarUsuario(Usuario usuario){
        return usuarioRepository.save(usuario);
    }
    public Optional<Usuario> buscarPorId(Long id){
        return usuarioRepository.findById(id);
    }
    public Optional<Usuario> buscarPorEmail(String email){
    return usuarioRepository.findByEmail(email);
    }
    public List<Usuario> listarUsuarios(){
    return usuarioRepository.findAll();
    }
}
