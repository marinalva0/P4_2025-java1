package med.voll.api.domain.atualizacao;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jdk.jfr.Category;

import java.util.Date;

public record DadosAtualizacaoLancamento(
        @NotNull
        Long id,
        @Size(max = 100)
        String descricao,
        @NotNull
        Date dataVencimento,
        Date dataPagamento,
        @Size(max = 255)
        String observacao,
        @NotNull
        Pessoa pessoa,
        @NotNull
        Categoria categoria,
        @NotNull
        TipoLancamento tipoLancamento,
        @BigDecimal valor
) {
}
