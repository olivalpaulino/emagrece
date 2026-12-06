package dobackaofront.emagrece.service;


import dobackaofront.emagrece.entity.Aluna;
import dobackaofront.emagrece.shared.exceptions.ResourceNotFoundException;
import dobackaofront.emagrece.repository.AlunaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlunaService {

    private final AlunaRepository repository;

    public AlunaService(AlunaRepository repository) {
        this.repository = repository;
    }

    public Aluna cadastrar(Aluna aluna) {
        aluna.setId(null);
        return repository.save(aluna);
    }

    public List<Aluna> listar() {
        return repository.findAll();
    }

    public Aluna buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Aluna não encontrada"
                        )
                );
    }

    public Aluna atualizar(Long id, Aluna dados) {

        Aluna aluna = buscarPorId(id);

        aluna.setNome(dados.getNome());
        aluna.setTelefone(dados.getTelefone());
        aluna.setEndereco(dados.getEndereco());
        aluna.setDataNascimento(dados.getDataNascimento());
        aluna.setSexo(dados.getSexo());
        aluna.setAltura(dados.getAltura());
        aluna.setPeso(dados.getPeso());

        return repository.save(aluna);
    }

    public void excluir(Long id) {
        Aluna aluna = buscarPorId(id);
        repository.delete(aluna);
    }
}
