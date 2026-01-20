package com.javanauta.cadastro_usuario.business;

import com.javanauta.cadastro_usuario.infrastructure.entitys.Usuario;
import com.javanauta.cadastro_usuario.infrastructure.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    } //assim eu to injetando a dependencia do repository pra poder usar as coisas de la mas eu podia usar um autowired



    public void salvarUsuario(Usuario usuario){
        repository.saveAndFlush(usuario);
    }//esse metodo é la do jpa q eu extendi e ele ja salva e fcha a conexao com o banco



    public Usuario buscarUsuarioPorEmail(String email){ //pra isso la na interface eu tenho que criar pq o jpa nao tem esse metodo ele tem a busca pelo id

        //esse orElse é pra tratar o opitional
        return repository.findByEmail(email).orElseThrow(
                () -> new RuntimeException("Email não encontrado")
        );
    }



    public void deletarUsuarioPorEmail(String email){//como nao tem no jpa eu tenho que colocar la na interface
        repository.deleteByEmail(email);
    }//no jpa nao tem



    //no jpa nao existe um metodo ja um possivel "updateById"
    //eu poderia salvar de novo em cima mas ai eu tenho que passar todos os dados por exemplo se eu vou mudar o email eu tbm teria que mandar o nome
    public void atualizarUsuarioPorId(Integer id, Usuario usuario){//to recebendo tanto a linha da tabela quanto o id
        Usuario usuarioEntity = repository.findById(id).orElseThrow(() ->
                new RuntimeException("Usuario não encontrado"));//aq to usando oq ja tem la no jpa mas eu podia buscar pelo email q eu criei la em cima o metodo
        Usuario usuarioAtualizado = Usuario.builder()
                .email(usuario.getEmail() != null ? usuario.getEmail() :
                        usuarioEntity.getEmail())//verifico se o usuario passou no body com usuario.getEmail()o email e se ele n tiver passado eu ja uso oq ta no usuarioEntity ou seja ja tava na tabela
                .nome(usuario.getNome() != null ? usuario.getNome() :
                        usuarioEntity.getNome())
                .id(usuarioEntity.getId())
                .build();

        repository.saveAndFlush(usuarioAtualizado);
    }
}
