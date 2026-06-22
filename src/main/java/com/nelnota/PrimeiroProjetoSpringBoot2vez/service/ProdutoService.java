package com.nelnota.PrimeiroProjetoSpringBoot2vez.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nelnota.PrimeiroProjetoSpringBoot2vez.dto.ProdutoDTO;
import com.nelnota.PrimeiroProjetoSpringBoot2vez.entity.ProdutoEntity;
import com.nelnota.PrimeiroProjetoSpringBoot2vez.repository.ProdutoRepository;

@Service
public class ProdutoService {

	@Autowired
	private ProdutoRepository produtoRepository;
	
	public List<ProdutoDTO> listarTodos(){
		List<ProdutoEntity> produto = produtoRepository.findAll();
		return produto.stream().map(ProdutoDTO::new).toList();
		
	}
	
	public void inserir(ProdutoDTO produto) {
		ProdutoEntity produtoEntity = new ProdutoEntity(produto);
		produtoRepository.save(produtoEntity);
	}
	
	public void alterar(ProdutoDTO produto) {
		ProdutoEntity produtoEntity = new ProdutoEntity(produto);
		produtoRepository.save(produtoEntity);
	}
	
	public void excluir(Long id) {
		ProdutoEntity produtoEntity = produtoRepository.findById(id).get();
		produtoRepository.delete(produtoEntity);
	}
	
	public ProdutoDTO buscarPeloId(Long id) {
		return new ProdutoDTO(produtoRepository.findById(id).get());
	}
}
