package com.javanauta.cadastro_usuario.infrastructure.entitys;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder //usado pra fazer o update
@Table(name = "usuario") //estou criando uma tab com nome de usurario se eu n faço isso ele cria com nome do arquivo
@Entity //dizendo que nao é class comun mas sim linha de uma tabela
public class Usuario {

    @Id //chave primaria da tab
    @GeneratedValue(strategy = GenerationType.AUTO)//o banco gera sozinho as chaves
    private Integer id;

    @Column(name = "email", unique = true)
    private String email;

    @Column(name = "nome")
    private String nome;
}
