package med.voll.api.controller;

import jakarta.validation.Valid;
import med.voll.api.domain.Usuario.Usuario;
import med.voll.api.infra.security.DadosTokensJWT;
import med.voll.api.infra.security.TokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("login")
public class AutenticacaoController {
    @Autowired
    private TokenService tokenService;
    private AuthenticationManager manager;
    @PostMapping
    public ResponseEntity efetuarLogin(@RequestBody @Valid DadosAutenticacao dados){
        var token = new UsernamePasswordAuthenticationToken(dados.login(), dados.login());
        var authentication = manager.authenticate(token);
        var tokenWJT = tokenService.gerarToken((Usuario) authentication.getPrincipal());

        //return ResponseEntity.ok(tokenService.gerarToken((Usuario)authentication.getPrincipal()));
        return ResponseEntity.ok(new DadosTokensJWT(tokenWJT));
    }

}
