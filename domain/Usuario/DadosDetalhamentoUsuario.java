package med.voll.api.domain.Usuario;

public record DadosDetalhamentoUsuario(Long id, String login){

    public DadosDetalhamentoUsuario(Usuario usuario){
        this(usuario.getId(), usuario.getLogin());
    }


}




