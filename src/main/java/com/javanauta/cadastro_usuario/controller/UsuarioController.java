package com.javanauta.cadastro_usuario.controller;

import com.javanauta.cadastro_usuario.business.UsuarioService;
import com.javanauta.cadastro_usuario.infrastructure.entitys.Usuario;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController // controlador de api
@RequestMapping("/usuario") //localhost:8081/usuario
@RequiredArgsConstructor // to fazendo a injeção necessaria das dependencias da service do UsuarioService
public class UsuarioController {

    private final UsuarioService usuarioService;

    @PostMapping
//    uso esse response entity pra eu ter os retornos certinhos
    public ResponseEntity<Void> salvarUsuario(@RequestBody Usuario usuario){ //O @RequestBody indica que o Spring deve pegar o JSON que você enviou no "corpo" da requisição e transformá-lo em um objeto Usuario.
        usuarioService.salvarUsuario(usuario);
        return ResponseEntity.ok().build(); //.ok().build()  Deu tudo certo, mas não preciso devolver nenhum dado no corpo.
    }

    @GetMapping
    public ResponseEntity<Usuario> buscarUsuarioPorEmail(@RequestParam String email){//@RequestParam, o que significa que na URL você escreverá algo como: .../usuario?email=ian@usp.br
        return ResponseEntity.ok(usuarioService.buscarUsuarioPorEmail(email)); //Deu certo e aqui está o JSON do usuário que você pediu.
    }

    @DeleteMapping
    public ResponseEntity<Void> deletarUsuarioPorEmail(@RequestParam String email){
        usuarioService.deletarUsuarioPorEmail(email);
        return ResponseEntity.ok().build();
    }

    @PutMapping
    public ResponseEntity<Void> atualizarUsuarioPorId(@RequestParam Integer id,
                                                      @RequestBody Usuario usuario){
        usuarioService.atualizarUsuarioPorId(id, usuario);
        return ResponseEntity.ok().build();
    }
}
