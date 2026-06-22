package com.nelnota.PrimeiroProjetoSpringBoot2vez.dto;

import org.springframework.beans.BeanUtils;

import com.nelnota.PrimeiroProjetoSpringBoot2vez.entity.ProdutoEntity;

public class ProdutoDTO {

private Long id;
	
	private String nome;
	
	private Integer preco;

	public ProdutoDTO(ProdutoEntity produto) {
		BeanUtils.copyProperties(produto, this);
	}
		
	public ProdutoDTO() {
		super();
		// TODO Auto-generated constructor stub
	}


	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Integer getPreco() {
		return preco;
	}

	public void setPreco(Integer preco) {
		this.preco = preco;
	}
}
