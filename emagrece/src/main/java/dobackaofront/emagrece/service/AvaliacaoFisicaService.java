package dobackaofront.emagrece.service;

import dobackaofront.emagrece.dto.AvaliacaoFisicaRequestDTO;
import dobackaofront.emagrece.dto.AvaliacaoFisicaResponseDTO;
import dobackaofront.emagrece.entity.Aluna;
import dobackaofront.emagrece.entity.AvaliacaoFisica;
import dobackaofront.emagrece.mappers.AvaliacaoFisicaMapper;
import dobackaofront.emagrece.repository.AlunaRepository;
import dobackaofront.emagrece.repository.AvaliacaoFisicaRepository;
import dobackaofront.emagrece.shared.exceptions.RegraNegocioException;
import dobackaofront.emagrece.shared.exceptions.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class AvaliacaoFisicaService {

    private final AvaliacaoFisicaRepository repository;
    private final AlunaRepository alunaRepository;
    private final AvaliacaoFisicaMapper mapper;

    public AvaliacaoFisicaService(
            AvaliacaoFisicaRepository repository,
            AlunaRepository alunaRepository,
            AvaliacaoFisicaMapper mapper) {

        this.repository = repository;
        this.alunaRepository = alunaRepository;
        this.mapper = mapper;
    }

    // CADASTRAR AVALIACAO

    @Transactional
    public AvaliacaoFisicaResponseDTO cadastrar(
            AvaliacaoFisicaRequestDTO dto) {

        Aluna aluna = buscarAluna(dto.alunaId());

        AvaliacaoFisica avaliacao = mapper.toEntity(dto, aluna);

        avaliacao.setImc(
                calcularImc(avaliacao.getPeso(), avaliacao.getAltura())
        );

        AvaliacaoFisica avaliacaoSalva = repository.save(avaliacao);

        return mapper.toDTO(avaliacaoSalva);
    }

    // LISTAR TODAS AS AVALIACOES

    public List<AvaliacaoFisicaResponseDTO> listar() {

        return repository
                .findAllByOrderByDataAvaliacaoDescIdDesc()
                .stream()
                .map(mapper::toDTO)
                .toList();
    }

    // BUSCAR AVALIACAO POR ID

    public AvaliacaoFisicaResponseDTO buscarPorId(Long id) {

        AvaliacaoFisica avaliacao = buscarEntidade(id);

        return mapper.toDTO(avaliacao);
    }

    // LISTAR HISTORICO DE UMA ALUNA

    public List<AvaliacaoFisicaResponseDTO> listarPorAluna(
            Long alunaId) {

        verificarExistenciaAluna(alunaId);

        return repository
                .findByAlunaIdOrderByDataAvaliacaoDescIdDesc(alunaId)
                .stream()
                .map(mapper::toDTO)
                .toList();
    }

    // BUSCAR AVALIACAO MAIS RECENTE

    public AvaliacaoFisicaResponseDTO buscarUltimaAvaliacao(
            Long alunaId) {

        verificarExistenciaAluna(alunaId);

        AvaliacaoFisica avaliacao = repository
                .findFirstByAlunaIdOrderByDataAvaliacaoDescIdDesc(alunaId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "A aluna ainda não possui avaliações físicas."
                ));

        return mapper.toDTO(avaliacao);
    }

    // ATUALIZAR AVALIACAO

    @Transactional
    public AvaliacaoFisicaResponseDTO atualizar(
            Long id,
            AvaliacaoFisicaRequestDTO dto) {

        AvaliacaoFisica avaliacao = buscarEntidade(id);

        if (!avaliacao.getAluna().getId().equals(dto.alunaId())) {
            throw new RegraNegocioException(
                    "Não é permitido alterar a aluna de uma avaliação."
            );
        }

        mapper.atualizarEntity(dto, avaliacao);

        avaliacao.setImc(
                calcularImc(avaliacao.getPeso(), avaliacao.getAltura())
        );

        AvaliacaoFisica avaliacaoAtualizada = repository.save(avaliacao);

        return mapper.toDTO(avaliacaoAtualizada);
    }

    // EXCLUIR AVALIACAO

    @Transactional
    public void excluir(Long id) {

        AvaliacaoFisica avaliacao = buscarEntidade(id);

        repository.delete(avaliacao);
    }

    // METODOS AUXILIARES

    private AvaliacaoFisica buscarEntidade(Long id) {

        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Avaliação física não encontrada. ID: " + id
                ));
    }

    private Aluna buscarAluna(Long alunaId) {

        return alunaRepository.findById(alunaId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Aluna não encontrada. ID: " + alunaId
                ));
    }

    private void verificarExistenciaAluna(Long alunaId) {

        if (!alunaRepository.existsById(alunaId)) {
            throw new ResourceNotFoundException(
                    "Aluna não encontrada. ID: " + alunaId
            );
        }
    }

    private BigDecimal calcularImc(
            BigDecimal peso,
            BigDecimal altura) {

        if (peso == null || peso.signum() <= 0) {
            throw new RegraNegocioException(
                    "O peso deve ser maior que zero."
            );
        }

        if (altura == null || altura.signum() <= 0) {
            throw new RegraNegocioException(
                    "A altura deve ser maior que zero."
            );
        }

        BigDecimal alturaAoQuadrado = altura.multiply(altura);

        return peso.divide(
                alturaAoQuadrado,
                2,
                RoundingMode.HALF_UP
        );
    }
}