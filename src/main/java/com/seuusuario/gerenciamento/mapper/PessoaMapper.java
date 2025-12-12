package com.seuusuario.gerenciamento.mapper;

import com.seuusuario.gerenciamento.model.Pessoa;
import com.seuusuario.gerenciamento.dto.PessoaDTO;

public class PessoaMapper {

    public static PessoaDTO toDTO(Pessoa pessoa) {
        return new PessoaDTO(pessoa.getId(), pessoa.getNome(), pessoa.getEmail());
    }

    public static Pessoa toEntity(PessoaDTO dto) {
        Pessoa pessoa = new Pessoa(dto.getNome(), dto.getEmail());
        pessoa.setId(dto.getId());
        return pessoa;
    }
}