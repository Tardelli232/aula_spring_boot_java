/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ernakh.demo.Controllers;

import com.ernakh.demo.Models.Pessoa;
import com.ernakh.demo.Repositories.PessoaRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

/**
 *
 * @author fabri
 */
//@Api(value = "Swagger2RestController", description = "REST APIs relacionada ao cadastro de PESSOAS")
@RestController
@RequestMapping("/pessoa")
public class PessoaController {
    
    @Autowired
    private PessoaRepository pessoaRepository;
    
    @GetMapping
    public List<Pessoa> getPessoas()
    {
            return pessoaRepository.findAll();
    }
    
    @GetMapping("/{id}")
    Pessoa getPessoa(@PathVariable Long id) 
    {
        try
        {
                return pessoaRepository.getOne(id);
        }
        catch (Exception e) 
        {
                return null;
        }
    }
    
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Pessoa adicionar(@RequestBody Pessoa pessoa)
    {
            return pessoaRepository.save(pessoa);
    }
    
    @DeleteMapping("/{id}")
    void deletePessoa(@PathVariable Long id) 
    {
            pessoaRepository.deleteById(id);
    }
    
    @PutMapping("/{id}")
    Pessoa updatePessoa(@RequestBody Pessoa novaPessoa, @PathVariable Long id) 
    {
        //Pessoa p = pessoaRepository.getOne(id);        
        Pessoa p = pessoaRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Pessoa não encontrada"
            ));

        p.setNome(novaPessoa.getNome());
        
        return pessoaRepository.save(p);
     }
    
    //private static final List<Pessoa> pessoas = new ArrayList<>();
    
    /*@PostMapping("/pessoa")
    @ResponseBody
    public Pessoa criar(@RequestBody Pessoa p) {
       pessoas.add(p); 
       return p;
    }

    @GetMapping("/pessoas")
    @ResponseBody
    public List<Pessoa> listar() {
        return pessoas;
    }

    @GetMapping("/pessoa/{nome}")
    @ResponseBody
    public Optional<Pessoa> buscar(@PathVariable String nome) {
        return pessoas.stream().filter(i -> i.getNome().equalsIgnoreCase(nome)).findFirst();
    }*/

    /*@PutMapping("/pessoa/{nome}")
    public Pessoa substituir(@PathVariable String nome, @RequestBody Pessoa p) {
        return service.substituir(id, req);
    }

    // PATCH /pessoa/{id}
    @PatchMapping("/{id}")
    public Tarefa atualizarParcial(@PathVariable Long id, @RequestBody PatchTarefaRequest req) {
        return service.atualizarParcial(id, req);
    }*/

    // DELETE /pessoa/{id}
    /*@DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        service.remover(id);
        return ResponseEntity.noContent().build(); // 204
    }*/
}
