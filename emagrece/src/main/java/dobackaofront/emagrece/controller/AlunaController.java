package dobackaofront.emagrece.controller;

import dobackaofront.emagrece.entity.Aluna;
import dobackaofront.emagrece.service.AlunaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/alunas")
public class AlunaController {

    private final AlunaService service;

    public AlunaController(AlunaService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Aluna cadastrar(@RequestBody @Valid Aluna aluna) {
        return service.cadastrar(aluna);
    }

    @GetMapping
    public List<Aluna> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Aluna buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Aluna atualizar(
            @PathVariable Long id,
            @RequestBody @Valid Aluna aluna) {

        return service.atualizar(id, aluna);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }
}