package com.javanauta.cadastro_usuario.infrastructure.repository;

import com.javanauta.cadastro_usuario.infrastructure.entitys.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;


//extende JpaRepository <Usuario, Integer> Indica para qual entidade este repositório trabalha (tab) e tipo do id
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    //optional evita o no pointer exception
    //só de seguiur o padrao da nomenclatura o spring ja entende o find é selec o by é where
    Optional<Usuario> findByEmail(String email);

    @Transactional //com essa anotação caso de qualquer erro ele NAO vai deletar e o save e o delete sao transactional normalmente
    void deleteByEmail(String email);
}