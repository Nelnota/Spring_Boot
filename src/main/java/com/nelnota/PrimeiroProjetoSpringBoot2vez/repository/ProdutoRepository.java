package com.nelnota.PrimeiroProjetoSpringBoot2vez.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nelnota.PrimeiroProjetoSpringBoot2vez.entity.ProdutoEntity;

public interface ProdutoRepository extends JpaRepository<ProdutoEntity, Long> {

}
