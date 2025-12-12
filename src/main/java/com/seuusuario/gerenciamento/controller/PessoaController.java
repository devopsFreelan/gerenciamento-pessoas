package com.seuusuario.gerenciamento.controller;

import com.seuusuario.gerenciamento.model.Pessoa;
import com.seuusuario.gerenciamento.dto.PessoaDTO;
import com.seuusuario.gerenciamento.mapper.PessoaMapper;
import com.seuusuario.gerenciamento.service.PessoaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/pessoas")
public class PessoaController {

    @Autowired
    private PessoaService pessoaService;

    @GetMapping
    public List<PessoaDTO> getAllPessoas() {
        return pessoaService.findAll().stream()
                .map(PessoaMapper::toDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PessoaDTO> getPessoaById(@PathVariable Long id) {
        return pessoaService.findById(id)
                .map(pessoa -> ResponseEntity.ok(PessoaMapper.toDTO(pessoa)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public PessoaDTO createPessoa(@RequestBody PessoaDTO pessoaDTO) {
        Pessoa pessoa = PessoaMapper.toEntity(pessoaDTO);
        Pessoa savedPessoa = pessoaService.save(pessoa);
        return PessoaMapper.toDTO(savedPessoa);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PessoaDTO> updatePessoa(@PathVariable Long id, @RequestBody PessoaDTO pessoaDTO) {
        try {
            Pessoa pessoaDetails = PessoaMapper.toEntity(pessoaDTO);
            Pessoa updatedPessoa = pessoaService.update(id, pessoaDetails);
            return ResponseEntity.ok(PessoaMapper.toDTO(updatedPessoa));
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePessoa(@PathVariable Long id) {
        try {
            pessoaService.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}