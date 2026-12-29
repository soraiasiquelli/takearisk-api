package com.soraia.takearisk.services;

import com.soraia.takearisk.excecao.UsuarioJaExisteException;
import com.soraia.takearisk.models.Perfil;
import com.soraia.takearisk.models.Usuario;
import com.soraia.takearisk.record.CadastroUsuarioDTO;
import com.soraia.takearisk.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public void cadastrarUsuario(CadastroUsuarioDTO dados){

        //Verificação de email

        Optional<Usuario> usuarioEncontrado = usuarioRepository.findByEmail(dados.email());

        if(usuarioEncontrado.isPresent()){
            throw  new UsuarioJaExisteException(String.format("O usuario com o email '%s' ja existe.", dados.email()));
        }else{
            Usuario usuario = new Usuario();
            usuario.setEmail(dados.email());
            String senha = passwordEncoder.encode(dados.password());
            usuario.setSenha(senha);
            usuario.setPerfil(Perfil.ANALISTA);

            usuarioRepository.save(usuario);
        }



    }
}
