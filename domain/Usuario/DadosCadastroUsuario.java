package med.voll.api.domain.Usuario;

import jakarta.validation.constraints.NotBlank;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;


public record DadosCadastroUsuario(String login, String senha){



}
