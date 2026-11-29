package dobackaofront.emagrece.entity;

import dobackaofront.emagrece.enums.Sexo;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;


@Entity
@Table(name = "alunas")
public class Aluna {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    @NotBlank(message = "O nome é obrigatório")
    private String nome;

    // 82 98210-7078
    @Column(nullable = false, length = 20)
    @NotBlank(message = "O telefone é obrigatório")
    private String telefone;

    @Embedded
    private Endereco endereco;

    @Column(name = "data_nascimento", nullable = false)
    @NotNull(message = "A data de nascimento é obrigatória")
    @Past(message = "A data de nascimento deve estar no passado")
    private LocalDate dataNascimento;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 15)
    @NotNull(message = "O sexo é obrigatório")
    private Sexo sexo;

    @Column(precision = 4, scale = 2)
    @Positive(message = "A altura deve ser maior que zero")
    private BigDecimal altura;

    @Column(precision = 5, scale = 2)
    @Positive(message = "O peso deve ser maior que zero")
    private BigDecimal peso;

    private String dataAvaliacao;

    public Aluna() {
    }

    // Getters e Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public Sexo getSexo() {
        return sexo;
    }

    public void setSexo(Sexo sexo) {
        this.sexo = sexo;
    }

    public BigDecimal getAltura() {
        return altura;
    }

    public void setAltura(BigDecimal altura) {
        this.altura = altura;
    }

    public BigDecimal getPeso() {
        return peso;
    }

    public void setPeso(BigDecimal peso) {
        this.peso = peso;
    }
}
