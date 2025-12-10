package com.github.ticomarques.jogadores.service;

import com.github.ticomarques.jogadores.model.Jogador;
import com.github.ticomarques.jogadores.repository.JogadorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class JogadorService {

    private final JogadorRepository repository;
    private final PasswordEncoder encoder;

    public void salvar(Jogador jogador){
        var senha = jogador.getSenha();
        jogador.setSenha(encoder.encode(senha));
        repository.save(jogador);
    }

    public Jogador obterPorLogin(String login){
        return repository.findByLogin(login);
    }

    public Jogador obterPorEmail(String email){
        return repository.findByEmail(email);
    }
}
