package com.nelnota.PrimeiroProjetoSpringBoot2vez.dto;

import org.springframework.beans.BeanUtils;

import com.nelnota.PrimeiroProjetoSpringBoot2vez.entity.UsuarioEntity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioDTO {

	private Long id;

	private String nome;

	private String login;

	private String senha;

	private String email;

	public UsuarioDTO(UsuarioEntity usuario) {
		BeanUtils.copyProperties(usuario, this);
	}

}
