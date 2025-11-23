package med.voll.api.domain.listagem;

public record DadosListagemPessoa(Long id,String nome,Boolean Pessoa) {
    public DadosListagemPessoa(Pessoa pessoa){
        this(pessoa.getId(),pessoa.getNome(),pessoa.getAtivo());

    }
}
