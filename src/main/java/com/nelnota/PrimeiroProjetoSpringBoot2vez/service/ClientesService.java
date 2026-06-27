package com.nelnota.PrimeiroProjetoSpringBoot2vez.service;

import java.util.List;

import org.springframework.data.convert.DtoInstantiatingConverter;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.nelnota.PrimeiroProjetoSpringBoot2vez.dto.ClientesDTO;
import com.nelnota.PrimeiroProjetoSpringBoot2vez.entity.ClientesEntity;
import com.nelnota.PrimeiroProjetoSpringBoot2vez.repository.ClientesRepository;

@Service
public class ClientesService {
    private final ClientesRepository clientesRepository;

    public ClientesService(ClientesRepository clientesRepository) {
        this.clientesRepository = clientesRepository;
    }
    
    public List<ClientesDTO> buscarTodos(){
        List<ClientesEntity> clientesEntity = clientesRepository.findAll();
      // return clientesEntity.stream().map(clientesEnt -> new ClientesDTO(clientesEnt)).toList();
      return clientesEntity.stream().map(ClientesDTO :: new).toList(); 
    }

    public ClientesDTO buscarPorId (Long id){
        return new ClientesDTO(clientesRepository.findById(id).get());
    }

    public void criar(ClientesDTO cliente){
        clientesRepository.save(new ClientesEntity(cliente));
    }

    public void atualizar(Long id, ClientesDTO clientesDTO){

        ClientesEntity clientesEntity = clientesRepository.findById(id).get();
        clientesEntity.setPassword(clientesDTO.getPassword());
        clientesRepository.save(clientesEntity);
    }

    public void deletar(Long id){
        clientesRepository.deleteById(id); 
    }


    
}