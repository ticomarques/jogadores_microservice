package com.github.ticomarques.jogadores.controller.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

public record JogadorDTO(
        @NotBlank (message = "Nome é campo obrigatorio!!")
        String nome,
        @NotBlank (message = "Sobrenome é campo obrigatorio!!")
        String sobrenome,
        @NotBlank (message = "Login é campo obrigatorio!!")
        String login,
        @NotBlank (message = "Campo senha obrigatorio!!")
        String senha,
        @Email (message = "Email inválido!!")
        @NotBlank (message = "Campo email obrigatorio!!")
        String email,
        List<String> roles
) {}
