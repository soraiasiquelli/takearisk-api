package com.soraia.takearisk.validacao;

import com.soraia.takearisk.models.Cliente;
import com.soraia.takearisk.models.EnumEmprego;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import static org.junit.jupiter.api.Assertions.*;


class ClienteValidatorTest {

    @Test
    public void validarClienteNulo(){
        //arranje
        Cliente clienteTeste = null;
        //act
        Executable response = () -> ClienteValidator.validarCliente(clienteTeste);
        //assert
        Assertions.assertThrows(IllegalArgumentException.class, response);
    }


}