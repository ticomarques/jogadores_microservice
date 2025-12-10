package com.github.ticomarques.jogadores.repository;

import com.github.ticomarques.jogadores.model.Jogador;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface JogadorRepository extends JpaRepository<Jogador, UUID>{
    Jogador findByLogin(String login);
    Jogador findByEmail(String email);
}
