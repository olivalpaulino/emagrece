package dobackaofront.emagrece.controller;

import dobackaofront.emagrece.dto.AvaliacaoFisicaRequestDTO;
import dobackaofront.emagrece.dto.AvaliacaoFisicaResponseDTO;
import dobackaofront.emagrece.service.AvaliacaoFisicaService;
import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/avaliacoes-fisicas")
public class AvaliacaoFisicaController {

    private final AvaliacaoFisicaService service;

    public AvaliacaoFisicaController(
            AvaliacaoFisicaService service) {

        this.service = service;
    }

    // CADASTRAR

    @PostMapping
    public ResponseEntity<AvaliacaoFisicaResponseDTO> cadastrar(
            @RequestBody @Valid AvaliacaoFisicaRequestDTO dto) {

        AvaliacaoFisicaResponseDTO avaliacao = service.cadastrar(dto);

        URI location = URI.create(
                "/avaliacoes-fisicas/" + avaliacao.id()
        );

        return ResponseEntity.created(location).body(avaliacao);
    }

    // LISTAR TODAS

    @GetMapping
    public ResponseEntity<List<AvaliacaoFisicaResponseDTO>> listar() {

        return ResponseEntity.ok(service.listar());
    }

    // BUSCAR POR ID

    @GetMapping("/{id}")
    public ResponseEntity<AvaliacaoFisicaResponseDTO> buscarPorId(
            @PathVariable Long id) {

        return ResponseEntity.ok(service.buscarPorId(id));
    }

    // HISTORICO DE UMA ALUNA

    @GetMapping("/aluna/{alunaId}")
    public ResponseEntity<List<AvaliacaoFisicaResponseDTO>> listarPorAluna(
            @PathVariable Long alunaId) {

        return ResponseEntity.ok(
                service.listarPorAluna(alunaId)
        );
    }

    // ULTIMA AVALIACAO DA ALUNA

    @GetMapping("/aluna/{alunaId}/ultima")
    public ResponseEntity<AvaliacaoFisicaResponseDTO> buscarUltima(
            @PathVariable Long alunaId) {

        return ResponseEntity.ok(
                service.buscarUltimaAvaliacao(alunaId)
        );
    }

    // ATUALIZAR

    @PutMapping("/{id}")
    public ResponseEntity<AvaliacaoFisicaResponseDTO> atualizar(
            @PathVariable Long id,
            @RequestBody @Valid AvaliacaoFisicaRequestDTO dto) {

        return ResponseEntity.ok(
                service.atualizar(id, dto)
        );
    }

    // EXCLUIR

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(
            @PathVariable Long id) {

        service.excluir(id);

        return ResponseEntity.noContent().build();
    }
}
