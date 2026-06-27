package com.nelnota.PrimeiroProjetoSpringBoot2vez.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.cdi.JpaRepositoryExtension;

import com.nelnota.PrimeiroProjetoSpringBoot2vez.entity.ClientesEntity;

public interface ClientesRepository extends JpaRepository<ClientesEntity, Long>  {
    
}