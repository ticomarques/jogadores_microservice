package com.github.ticomarques.jogadores.security;

import com.github.ticomarques.jogadores.model.Jogador;
import com.github.ticomarques.jogadores.service.JogadorService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final JogadorService service;

    @Override
    public UserDetails loadUserByUsername(String login) throws UsernameNotFoundException {
        Jogador jogador = service.obterPorLogin(login);

        if(jogador == null){
            throw new UsernameNotFoundException("jogador não encontrado!");
        }

        return User.builder()
                .username(jogador.getLogin())
                .password(jogador.getSenha())
                .roles(jogador.getRoles().toArray(new String[jogador.getRoles().size()]))
                .build();
    }
}
