package com.soraia.takearisk.validacao;

import com.soraia.takearisk.models.Cliente;
import org.springframework.stereotype.Service;

@Service
public class ClienteValidator {


    public static String validarCliente(Cliente cliente){

        if(cliente == null) {
            throw new IllegalArgumentException("Cliente não pode ser nulo");
        } else if(cliente.getNome() == null || cliente.getNome().isBlank()){
            throw new IllegalArgumentException("O nome não pode ser vazio");
        }else if(!cliente.getNome().contains("@")){
            throw new IllegalArgumentException("Email invalido");
        }else{
            return "Tudo certo no recebimento do cliente";
        }

    }


}
