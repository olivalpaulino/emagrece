package dobackaofront.emagrece.mappers;

import dobackaofront.emagrece.dto.AvaliacaoFisicaRequestDTO;
import dobackaofront.emagrece.dto.AvaliacaoFisicaResponseDTO;
import dobackaofront.emagrece.entity.Aluna;
import dobackaofront.emagrece.entity.AvaliacaoFisica;
import org.springframework.stereotype.Component;

@Component
public class AvaliacaoFisicaMapper {

    public AvaliacaoFisica toEntity(
            AvaliacaoFisicaRequestDTO dto,
            Aluna aluna) {

        AvaliacaoFisica avaliacao = new AvaliacaoFisica();

        avaliacao.setAluna(aluna);

        atualizarEntity(dto, avaliacao);

        return avaliacao;
    }

    public void atualizarEntity(
            AvaliacaoFisicaRequestDTO dto,
            AvaliacaoFisica avaliacao) {

        avaliacao.setDataAvaliacao(dto.dataAvaliacao());
        avaliacao.setTipoAvaliacao(dto.tipoAvaliacao());
        avaliacao.setPeso(dto.peso());
        avaliacao.setAltura(dto.altura());

        avaliacao.setPercentualGordura(
                dto.percentualGordura());

        avaliacao.setCircunferenciaBraco(
                dto.circunferenciaBraco());

        avaliacao.setCircunferenciaPeito(
                dto.circunferenciaPeito());

        avaliacao.setCircunferenciaCintura(
                dto.circunferenciaCintura());

        avaliacao.setCircunferenciaAbdomen(
                dto.circunferenciaAbdomen());

        avaliacao.setCircunferenciaQuadril(
                dto.circunferenciaQuadril());

        avaliacao.setCircunferenciaCoxa(
                dto.circunferenciaCoxa());

        avaliacao.setObjetivo(dto.objetivo());
        avaliacao.setObservacoes(dto.observacoes());
    }

    public AvaliacaoFisicaResponseDTO toDTO(
            AvaliacaoFisica avaliacao) {

        return new AvaliacaoFisicaResponseDTO(

                avaliacao.getId(),
                avaliacao.getAluna().getId(),
                avaliacao.getAluna().getNome(),
                avaliacao.getDataAvaliacao(),
                avaliacao.getTipoAvaliacao(),
                avaliacao.getPeso(),
                avaliacao.getAltura(),
                avaliacao.getImc(),
                avaliacao.getPercentualGordura(),
                avaliacao.getCircunferenciaBraco(),
                avaliacao.getCircunferenciaPeito(),
                avaliacao.getCircunferenciaCintura(),
                avaliacao.getCircunferenciaAbdomen(),
                avaliacao.getCircunferenciaQuadril(),
                avaliacao.getCircunferenciaCoxa(),
                avaliacao.getObjetivo(),
                avaliacao.getObservacoes()

        );
    }
}