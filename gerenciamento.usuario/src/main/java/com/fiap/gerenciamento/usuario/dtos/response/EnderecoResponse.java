package com.fiap.gerenciamento.usuario.dtos.response;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class EnderecoResponse {


    public String rua;

    public String cep;

    public String cidade;

    public String numero;
}
