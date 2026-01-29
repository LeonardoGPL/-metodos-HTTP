/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.facens.Controllers;

import com.example.facens.Models.Pessoa;
import com.example.facens.Repositories.PessoaRepository;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

/**
 *
 * @author leogo
 */
@RestController
@RequestMapping("/pessoa")
public class PessoaController {
    //private static final List<Pessoa> pessoas=new ArrayList<>();

    @Autowired
    private PessoaRepository pessoaRepository;

    @GetMapping
    public List<Pessoa> getPessoas() {
        return pessoaRepository.findAll();
    }

    @GetMapping("/{id}")
    Pessoa getPessoa(@PathVariable Long id) {

        return pessoaRepository.findById(id).orElse(null);

    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Pessoa adicionar(@RequestBody Pessoa pessoa) {
        return pessoaRepository.save(pessoa);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deletePessoa(@PathVariable Long id) {
        pessoaRepository.deleteById(id);
        return ResponseEntity.noContent().build();

    }

    @PutMapping("/{id}")
    Pessoa updatePessoa(@RequestBody Pessoa novaPessoa, @PathVariable Long id) {
        //Pessoa p = pessoaRepository.getOne(id);
        Pessoa p = pessoaRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pessoa não encontrada"));

        p.setNome(novaPessoa.getNome());
        return pessoaRepository.save(p);

    }

    /**
     * @DeleteMapping("/limpar-tudo") public void limparBanco() {
     * pessoaRepository.deleteAll(); // Remove todos os registros um por um }
     */
    @PatchMapping("/{id}")
    public Pessoa AtualizacaoPessoa(@RequestBody Pessoa novaPessoa, @PathVariable Long id) {
        Pessoa pessoaExistente = pessoaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pessoa não encontrada"));

        if (novaPessoa.getNome() != null) {
            pessoaExistente.setNome(novaPessoa.getNome());
        }

        return pessoaRepository.save(pessoaExistente);
    }

    /**
     * @PostMapping("/pessoa")
     * @ResponseBody public Pessoa criar (@RequestBody Pessoa p){
     * pessoas.add(p); return p; }
     *
     * @GetMapping("/pessoas")
     * @ResponseBody public List<Pessoa>listar(){ return pessoas; }
     *
     * @GetMapping("/pessoa/{nome}")
     * @ResponseBody public Optional<Pessoa>buscar(@PathVariable String nome){
     * return pessoas.stream().filter(i ->
     * i.getNome().equalsIgnoreCase(nome)).findFirst(); }
     */
}
