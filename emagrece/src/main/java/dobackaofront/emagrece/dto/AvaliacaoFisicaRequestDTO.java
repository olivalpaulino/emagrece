package dobackaofront.emagrece.dto;

import dobackaofront.emagrece.enums.TipoAvaliacao;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public record AvaliacaoFisicaRequestDTO(

        @NotNull(message = "O ID da aluna é obrigatório")
        @Positive
        Long alunaId,

        @NotNull(message = "A data da avaliação é obrigatória")
        @PastOrPresent(message = "A data não pode estar no futuro")
        LocalDate dataAvaliacao,

        @NotNull(message = "O tipo de avaliação é obrigatório")
        TipoAvaliacao tipoAvaliacao,

        @NotNull(message = "O peso é obrigatório")
        @Positive(message = "O peso deve ser maior que zero")
        @Digits(integer = 3, fraction = 2)
        BigDecimal peso,

        @NotNull(message = "A altura é obrigatória")
        @Positive(message = "A altura deve ser maior que zero")
        @Digits(integer = 1, fraction = 2)
        BigDecimal altura,

        @DecimalMin("0.00")
        @DecimalMax("100.00")
        @Digits(integer = 3, fraction = 2)
        BigDecimal percentualGordura,

        @Positive
        @Digits(integer = 3, fraction = 2)
        BigDecimal circunferenciaBraco,

        @Positive
        @Digits(integer = 3, fraction = 2)
        BigDecimal circunferenciaPeito,

        @Positive
        @Digits(integer = 3, fraction = 2)
        BigDecimal circunferenciaCintura,

        @Positive
        @Digits(integer = 3, fraction = 2)
        BigDecimal circunferenciaAbdomen,

        @Positive
        @Digits(integer = 3, fraction = 2)
        BigDecimal circunferenciaQuadril,

        @Positive
        @Digits(integer = 3, fraction = 2)
        BigDecimal circunferenciaCoxa,

        @Size(max = 500)
        String objetivo,

        @Size(max = 2000)
        String observacoes

) {
}