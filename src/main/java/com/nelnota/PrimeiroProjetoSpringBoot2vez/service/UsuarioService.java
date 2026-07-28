package com.nelnota.PrimeiroProjetoSpringBoot2vez.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nelnota.PrimeiroProjetoSpringBoot2vez.dto.ClientesDTO;
import com.nelnota.PrimeiroProjetoSpringBoot2vez.dto.UsuarioDTO;
import com.nelnota.PrimeiroProjetoSpringBoot2vez.entity.UsuarioEntity;
import com.nelnota.PrimeiroProjetoSpringBoot2vez.repository.ProdutoRepository;
import com.nelnota.PrimeiroProjetoSpringBoot2vez.repository.UsuarioRepository;

@Service
public class UsuarioService {

	@Autowired
	private UsuarioRepository usuarioRepository;

	public List<UsuarioDTO> ListarTodos() {
		List<UsuarioEntity> usuarios = usuarioRepository.findAll();
		return usuarios.stream().map(UsuarioDTO::new).toList();

	}

	public UsuarioDTO buscarPorId(Long id) {
		return new UsuarioDTO(usuarioRepository.findById(id).get());
	}

	public void inserir(UsuarioDTO usuario) {
		UsuarioEntity usuarioEntity = new UsuarioEntity(usuario);
		usuarioRepository.save(usuarioEntity);
	}

	public UsuarioDTO alterar(UsuarioDTO usuario) {
		UsuarioEntity usuarioEntity = new UsuarioEntity(usuario);
		return new UsuarioDTO(usuarioRepository.save(usuarioEntity));
	}

	public void excluir(Long id) {
		UsuarioEntity usuario = usuarioRepository.findById(id).get();
		usuarioRepository.delete(usuario);
	}

}
