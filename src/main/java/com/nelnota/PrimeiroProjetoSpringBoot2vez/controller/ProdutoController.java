package com.nelnota.PrimeiroProjetoSpringBoot2vez.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nelnota.PrimeiroProjetoSpringBoot2vez.dto.ProdutoDTO;
import com.nelnota.PrimeiroProjetoSpringBoot2vez.service.ProdutoService;

@RestController
@RequestMapping(value = "/produto")
public class ProdutoController {

	@Autowired
	private ProdutoService produtoService;
	
	@GetMapping
	public List<ProdutoDTO> listarTodos(){
		return produtoService.listarTodos();
	}
	
	@PostMapping
	public void inserir(@RequestBody ProdutoDTO produto) {
		produtoService.inserir(produto);
	}
	
	@PutMapping
	public ResponseEntity<Void> alterar(@RequestBody ProdutoDTO produto) {
		produtoService.alterar(produto);
		return ResponseEntity.ok().build();
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> excluir (@PathVariable("id") Long id){
		produtoService.excluir(id);
		return ResponseEntity.ok().build();
	}
}
