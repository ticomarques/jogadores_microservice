package com.github.ticomarques.jogadores.controller;

import com.github.ticomarques.jogadores.controller.dto.JogadorDTO;
import com.github.ticomarques.jogadores.controller.mappers.JogadorMapper;
import com.github.ticomarques.jogadores.service.JogadorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("jogadores")
@RequiredArgsConstructor
public class JogadorController {
    private final JogadorService service;
    private final JogadorMapper mapper;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void salvar(@RequestBody @Valid JogadorDTO dto){
        var jogador = mapper.toEntity(dto);
        service.salvar(jogador);
    }
}
