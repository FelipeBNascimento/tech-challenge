package com.fiap.gerenciamento.usuario.service;

import com.fiap.gerenciamento.usuario.domain.UsuarioEntity;
import com.fiap.gerenciamento.usuario.dtos.ConverterDtos;
import com.fiap.gerenciamento.usuario.dtos.request.UsuarioRequest;
import com.fiap.gerenciamento.usuario.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository repository;
    private final ConverterDtos converterDtos;
    private final PasswordEncoder passwordEncoder;


    public void cadastrarUsuario(UsuarioRequest usuarioRequest){


        UsuarioEntity usuarioNovo  = converterDtos.paraUsuarioEntity(usuarioRequest);

        usuarioNovo.setSenha(passwordEncoder.encode(usuarioRequest.getSenha()));


        repository.save(usuarioNovo);


    }


}
