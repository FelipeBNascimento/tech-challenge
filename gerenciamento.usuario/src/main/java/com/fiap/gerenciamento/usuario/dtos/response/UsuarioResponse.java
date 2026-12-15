package com.fiap.gerenciamento.usuario.dtos.response;

import com.fiap.gerenciamento.usuario.domain.Endereco;
import com.fiap.gerenciamento.usuario.domain.TipoUsuario;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UsuarioResponse {

    public Long id;

    public String nome;

    public LocalDateTime data;

    public TipoUsuario tipoUsuario;

    public String email;

    public LocalDateTime dataAtualizacao;

    public EnderecoResponse endereco;


}
