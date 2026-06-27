package com.nelnota.PrimeiroProjetoSpringBoot2vez.controller;

import org.springframework.web.bind.annotation.RestController;

import com.nelnota.PrimeiroProjetoSpringBoot2vez.dto.ClientesDTO;
import com.nelnota.PrimeiroProjetoSpringBoot2vez.service.ClientesService;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping(value ="/clientes")
public class ClientesController {
    private final ClientesService clientesService;

    public ClientesController(ClientesService clientesService) {
        this.clientesService = clientesService;
    }
    
    @GetMapping
    public List<ClientesDTO> listarTodos(){
        return clientesService.buscarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClientesDTO> buscarPorId(@PathVariable("id") Long id){
        return ResponseEntity.ok(clientesService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<String> criar(@RequestBody ClientesDTO clientesDTO){
        clientesService.criar(clientesDTO);
        return ResponseEntity.ok("Criado com sucesso");
    }
    @PutMapping("/{id}")
    public ResponseEntity<String> atualizar(@PathVariable("id") long id, @RequestBody ClientesDTO clientesDTO){
        
        clientesService.atualizar(id, clientesDTO);

        return ResponseEntity.ok("Alterado com sucesso");

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletar(@PathVariable("id") Long id){
        clientesService.deletar(id);
        return ResponseEntity.ok("Deletado com sucesso");
    }


}