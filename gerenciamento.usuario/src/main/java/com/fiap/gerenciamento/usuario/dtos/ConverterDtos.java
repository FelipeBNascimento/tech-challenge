package com.fiap.gerenciamento.usuario.dtos;

import com.fiap.gerenciamento.usuario.domain.Endereco;
import com.fiap.gerenciamento.usuario.domain.UsuarioEntity;
import com.fiap.gerenciamento.usuario.dtos.request.EnderecoRequest;
import com.fiap.gerenciamento.usuario.dtos.request.UsuarioRequest;
import com.fiap.gerenciamento.usuario.dtos.response.EnderecoResponse;
import com.fiap.gerenciamento.usuario.dtos.response.UsuarioResponse;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class ConverterDtos {




    public UsuarioEntity paraUsuarioEntity(UsuarioRequest request){

        UsuarioEntity usuario = new UsuarioEntity();

        usuario.setNome(request.getNome());
        usuario.setEmail(request.getEmail());
        usuario.setLogin(request.getLogin());
        usuario.setSenha(request.getSenha());
        usuario.setDataAtualizacao(LocalDateTime.now());
        usuario.setTipoUsuario(request.getTipoUsuario());
        usuario.setEndereco(paraEndereco(request.getEndereco()));

        return usuario;

    }

    public Endereco paraEndereco(EnderecoRequest request) {
        if (request == null) {
            return null;
        }

        Endereco endereco = new Endereco();
        endereco.setRua(request.getRua());
        endereco.setCep(request.getCep());
        endereco.setCidade(request.getCidade());
        endereco.setNumero(request.getNumero());

        return endereco;
    }


    public EnderecoResponse paraEnderecoResponse(Endereco entity) {
        if (entity == null) {
            return null;
        }

        EnderecoResponse endereco = new EnderecoResponse();

        endereco.setRua(entity.getRua());
        endereco.setCep(entity.getCep());
        endereco.setCidade(entity.getCidade());
        endereco.setNumero(entity.getNumero());

        return endereco;
    }

    public UsuarioResponse paraUsuarioResponse(UsuarioEntity entity){

        UsuarioResponse usuarioResponse = new UsuarioResponse();

        usuarioResponse.setNome(entity.getNome());
        usuarioResponse.setEmail(entity.getEmail());
        usuarioResponse.setDataAtualizacao(LocalDateTime.now());
        usuarioResponse.setTipoUsuario(entity.getTipoUsuario());
        usuarioResponse.setEndereco(paraEnderecoResponse(entity.getEndereco()));

        return usuarioResponse;


    }

}

