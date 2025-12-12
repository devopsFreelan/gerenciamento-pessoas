package com.seuusuario.gerenciamento;

import com.seuusuario.gerenciamento.model.Pessoa;
import com.seuusuario.gerenciamento.repository.PessoaRepository;
import com.seuusuario.gerenciamento.service.PessoaService;
import com.seuusuario.gerenciamento.exception.PessoaNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class PessoaServiceTest {

    @Mock
    private PessoaRepository pessoaRepository;

    @InjectMocks
    private PessoaService pessoaService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testFindAll() {
        Pessoa pessoa1 = new Pessoa("João", "joao@example.com");
        Pessoa pessoa2 = new Pessoa("Maria", "maria@example.com");
        when(pessoaRepository.findAll()).thenReturn(Arrays.asList(pessoa1, pessoa2));

        List<Pessoa> pessoas = pessoaService.findAll();

        assertEquals(2, pessoas.size());
        verify(pessoaRepository, times(1)).findAll();
    }

    @Test
    void testFindById() {
        Pessoa pessoa = new Pessoa("João", "joao@example.com");
        when(pessoaRepository.findById(1L)).thenReturn(Optional.of(pessoa));

        Optional<Pessoa> result = pessoaService.findById(1L);

        assertTrue(result.isPresent());
        assertEquals("João", result.get().getNome());
    }

    @Test
    void testSave() {
        Pessoa pessoa = new Pessoa("João", "joao@example.com");
        when(pessoaRepository.save(pessoa)).thenReturn(pessoa);

        Pessoa result = pessoaService.save(pessoa);

        assertEquals("João", result.getNome());
        verify(pessoaRepository, times(1)).save(pessoa);
    }

    @Test
    void testUpdate() {
        Pessoa existingPessoa = new Pessoa("João", "joao@example.com");
        existingPessoa.setId(1L);
        Pessoa updatedDetails = new Pessoa("João Silva", "joao.silva@example.com");

        when(pessoaRepository.findById(1L)).thenReturn(Optional.of(existingPessoa));
        when(pessoaRepository.save(existingPessoa)).thenReturn(existingPessoa);

        Pessoa result = pessoaService.update(1L, updatedDetails);

        assertEquals("João Silva", result.getNome());
        assertEquals("joao.silva@example.com", result.getEmail());
    }

    @Test
    void testUpdateNotFound() {
        Pessoa updatedDetails = new Pessoa("João Silva", "joao.silva@example.com");
        when(pessoaRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(PessoaNotFoundException.class, () -> pessoaService.update(1L, updatedDetails));
    }

    @Test
    void testDeleteById() {
        when(pessoaRepository.existsById(1L)).thenReturn(true);

        pessoaService.deleteById(1L);

        verify(pessoaRepository, times(1)).deleteById(1L);
    }

    @Test
    void testDeleteByIdNotFound() {
        when(pessoaRepository.existsById(1L)).thenReturn(false);

        assertThrows(PessoaNotFoundException.class, () -> pessoaService.deleteById(1L));
    }
}