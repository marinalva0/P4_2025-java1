package med.voll.api.domain.atualizacao;

import jakarta.validation.constraints.NotNull;
import med.voll.api.domain.endereco.DadosEndereco;

public record DadosAtualizacaoPessoa(
        @NotNull
        Long id,
        String none,
        DadosEndereco endereco) {
}
