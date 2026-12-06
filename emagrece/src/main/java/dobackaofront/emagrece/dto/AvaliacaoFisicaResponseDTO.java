package dobackaofront.emagrece.dto;

import dobackaofront.emagrece.enums.TipoAvaliacao;

import java.math.BigDecimal;
import java.time.LocalDate;

public record AvaliacaoFisicaResponseDTO(

        Long id,
        Long alunaId,
        String nomeAluna,
        LocalDate dataAvaliacao,
        TipoAvaliacao tipoAvaliacao,
        BigDecimal peso,
        BigDecimal altura,
        BigDecimal imc,
        BigDecimal percentualGordura,
        BigDecimal circunferenciaBraco,
        BigDecimal circunferenciaPeito,
        BigDecimal circunferenciaCintura,
        BigDecimal circunferenciaAbdomen,
        BigDecimal circunferenciaQuadril,
        BigDecimal circunferenciaCoxa,
        String objetivo,
        String observacoes

) {
}