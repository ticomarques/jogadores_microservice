package com.github.ticomarques.jogadores.controller.mappers;

import com.github.ticomarques.jogadores.controller.dto.JogadorDTO;
import com.github.ticomarques.jogadores.model.Jogador;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface JogadorMapper {
    Jogador toEntity(JogadorDTO dto);
}
