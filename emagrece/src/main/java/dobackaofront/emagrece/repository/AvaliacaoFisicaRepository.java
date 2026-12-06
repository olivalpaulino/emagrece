package dobackaofront.emagrece.repository;

import dobackaofront.emagrece.entity.AvaliacaoFisica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.EntityGraph;

import java.util.List;
import java.util.Optional;

public interface AvaliacaoFisicaRepository
        extends JpaRepository<AvaliacaoFisica, Long> {

    // Listar todas as avaliações, das mais recentes às mais antigas.
    @EntityGraph(attributePaths = "aluna")
    List<AvaliacaoFisica>
    findAllByOrderByDataAvaliacaoDescIdDesc();

    // Consultar o histórico de uma aluna.
    @EntityGraph(attributePaths = "aluna")
    List<AvaliacaoFisica>
    findByAlunaIdOrderByDataAvaliacaoDescIdDesc(
            Long alunaId
    );

    // Buscar a avaliação mais recente de uma aluna.
    @EntityGraph(attributePaths = "aluna")
    Optional<AvaliacaoFisica>
    findFirstByAlunaIdOrderByDataAvaliacaoDescIdDesc(
            Long alunaId
    );
}