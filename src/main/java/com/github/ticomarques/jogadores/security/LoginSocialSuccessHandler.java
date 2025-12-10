package com.github.ticomarques.jogadores.security;

import com.github.ticomarques.jogadores.model.Jogador;
import com.github.ticomarques.jogadores.service.JogadorService;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.SavedRequestAwareAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;

@Component
@RequiredArgsConstructor
public class LoginSocialSuccessHandler extends SavedRequestAwareAuthenticationSuccessHandler {

    private static final String SENHA_PADRAO = "321";

    private final JogadorService jogadorService;

    @Override
    public void onAuthenticationSuccess(
            HttpServletRequest request,
            HttpServletResponse response,
            Authentication authentication) throws ServletException, IOException {

        OAuth2AuthenticationToken auth2AuthenticationToken = (OAuth2AuthenticationToken) authentication;
        OAuth2User oAuth2User = auth2AuthenticationToken.getPrincipal();

        String email = oAuth2User.getAttribute("email");

        Jogador jogador = jogadorService.obterPorEmail(email);

        if(jogador == null){
            jogador = CadastrarUsuarioNaBase(email);
        }

        authentication = new CustomAuthentication(jogador);

        SecurityContextHolder.getContext().setAuthentication(authentication);

        super.onAuthenticationSuccess(request, response, authentication);
    }

    private Jogador CadastrarUsuarioNaBase(String email) {
        Jogador usuario;
        usuario = new Jogador();
        usuario.setEmail(email);

        usuario.setLogin(ObterLoginApartirEmail(email));

        usuario.setSenha(SENHA_PADRAO);
        usuario.setRoles(List.of("OPERADOR"));

        jogadorService.salvar(usuario);
        return usuario;
    }

    private String ObterLoginApartirEmail(String email) {
        return email.substring(0, email.indexOf("@"));
    }
}
