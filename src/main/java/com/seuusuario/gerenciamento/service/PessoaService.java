package com.seuusuario.gerenciamento.service;

import com.seuusuario.gerenciamento.model.Pessoa;
import com.seuusuario.gerenciamento.repository.PessoaRepository;
import com.seuusuario.gerenciamento.exception.PessoaNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PessoaService {

    @Autowired
    private PessoaRepository pessoaRepository;

    public List<Pessoa> findAll() {
        return pessoaRepository.findAll();
    }

    public Optional<Pessoa> findById(Long id) {
        return pessoaRepository.findById(id);
    }

    public Pessoa save(Pessoa pessoa) {
        return pessoaRepository.save(pessoa);
    }

    public Pessoa update(Long id, Pessoa pessoaDetails) {
        Pessoa pessoa = pessoaRepository.findById(id)
                .orElseThrow(() -> new PessoaNotFoundException("Pessoa not found with id: " + id));
        pessoa.setNome(pessoaDetails.getNome());
        pessoa.setEmail(pessoaDetails.getEmail());
        return pessoaRepository.save(pessoa);
    }

    public void deleteById(Long id) {
        if (!pessoaRepository.existsById(id)) {
            throw new PessoaNotFoundException("Pessoa not found with id: " + id);
        }
        pessoaRepository.deleteById(id);
    }
}