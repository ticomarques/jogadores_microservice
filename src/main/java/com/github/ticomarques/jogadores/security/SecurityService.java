package com.github.ticomarques.jogadores.security;

import com.github.ticomarques.jogadores.model.Jogador;
import com.github.ticomarques.jogadores.service.JogadorService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SecurityService {

    private final JogadorService jogadorService;

    public Jogador obterJogadorLogado(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if(authentication instanceof CustomAuthentication customAuth){
            return customAuth.getJogador();
        }

        return null;
    }
}
