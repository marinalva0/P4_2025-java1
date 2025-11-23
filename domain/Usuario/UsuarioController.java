package med.voll.api.domain.Usuario;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponents;
import org.springframework.web.util.UriComponentsBuilder;

import static med.voll.api.domain.Usuario.UsuarioRepository.repository;

@RestController
@RequestMapping("/Cadastros")
public class UsuarioController {

    @Autowired
    private UsuarioRepository repository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @PostMapping
    @Transactional
    public ResponseEntity Cadastros(@RequestBody @Valid DadosCadastroUsuario dados,
                                    UriComponentsBuilder uribuiilder){
        if (repository.findAllByLogin(dados.login()) != null){
            return ResponseEntity.badRequest().body("Login la Realizado!");
        }
        //aqui vai criptograr a senha
        var senhaCriptografada = passwordEncoder.encode(dados.senha());
        var usuario = new Usuario(dados.login(),senhaCriptografada);
        //salva o usuario no bando de dados
        repository.save(usuario);
        var uri = uribuiilder.path("/Cadastros/{id}")
                .buildAndExpand(usuario.getId()).toUri();
        return ResponseEntity.created(uri)
                .body(new DadosDetalhamentoUsuario(Usuario));

    }
    public record DadosDetalhamentoUsuario(Long id, String ligin){
        public DadosDetalhamentoUsuario(Usuario usuario){
            this(usuario.getId(), usuario.getLogin());
        }

    }

    public record DadosCadastroUsuario(
            @NotBlank(message = "Login é Obrigatorio!")
            String login,
            @NotBlank(message = "Senha é obrigatoria!")
            String senha
    ){
    }
    // Permite o acesso ao endpoint /usuario sem autenticação
       req.requestMatchers("/usuarios").permitAll();

public Usuario(String login, String senha){
    this.login = login;
    this.senha = senha;
}
private record DadosErroValidadcao(String campo, String mensagem){
    public DadosErroValidadcao(FieldError erro){
        this(erro.getField(), erro.getDefaultMessage());
    }
}
//ISOMNIA
//"login": "1234@gmail.com","senha": "123654"
}
