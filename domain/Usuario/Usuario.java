package med.voll.api.domain.Usuario;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.Collection;
import java.util.List;

@Table(name = "Usuario")
@Entity(name = "Usuario")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")

public class Usuario implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String login;
    private String senha;

    @Override
    public Collection<? extends GrantedAuthority>grantedAuthorities(){
        return List.of(new SimpleGrantedAuthority("ROLE_USER"));
    }

    @Override
    public String getPassword() {
        return senha; // Retorna o campo de senha
    }
    @Override
    public String getUsername() {
        return login; // Retorna o campo de login
    }
    @Override
    public boolean isAccountNonExpired() {
        return true; // Conta nunca expira
    }
    @Override
    public boolean isAccountNonLocked() {
        return true; // Conta nunca é bloqueada
    }
    @Override
    public boolean isCredentialsNonExpired() {
        return true; // Senha/Credenciais nunca expiram
    }
    @Override
    public boolean isEnabled() {
        return true; // A conta está sempre habilitada para acesso
    }


}
