package com.nelnota.PrimeiroProjetoSpringBoot2vez.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nelnota.PrimeiroProjetoSpringBoot2vez.entity.UsuarioEntity;

public interface UsuarioRepository extends JpaRepository<UsuarioEntity, Long>{

}
