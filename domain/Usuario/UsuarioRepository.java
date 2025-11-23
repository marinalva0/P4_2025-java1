package med.voll.api.domain.Usuario;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;

public interface UsuarioRepository extends JpaRepository <Usuario, Long> {
    @Autowired
    private UsuarioRepository repository;

    UserDetails findAllByLogin(String username);
    repository.save(usuario);
   retuen null;


}
