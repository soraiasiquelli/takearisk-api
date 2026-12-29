package com.soraia.takearisk.excecao;

public class UsuarioJaExisteException extends RuntimeException {

    // Construtor único que aceita qualquer mensagem de texto
    public UsuarioJaExisteException(String mensagem) {
        super(mensagem);
    }
}
