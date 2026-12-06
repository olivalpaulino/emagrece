package dobackaofront.emagrece.entity;

import dobackaofront.emagrece.enums.TipoAvaliacao;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "avaliacoes_fisicas")
public class AvaliacaoFisica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "aluna_id", nullable = false)
    private Aluna aluna;

    @Column(nullable = false)
    private LocalDate dataAvaliacao;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TipoAvaliacao tipoAvaliacao;

    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal peso;

    @Column(nullable = false, precision = 3, scale = 2)
    private BigDecimal altura;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal imc;

    @Column(precision = 5, scale = 2)
    private BigDecimal percentualGordura;

    @Column(precision = 5, scale = 2)
    private BigDecimal circunferenciaBraco;

    @Column(precision = 5, scale = 2)
    private BigDecimal circunferenciaPeito;

    @Column(precision = 5, scale = 2)
    private BigDecimal circunferenciaCintura;

    @Column(precision = 5, scale = 2)
    private BigDecimal circunferenciaAbdomen;

    @Column(precision = 5, scale = 2)
    private BigDecimal circunferenciaQuadril;

    @Column(precision = 5, scale = 2)
    private BigDecimal circunferenciaCoxa;

    @Column(length = 500)
    private String objetivo;

    @Column(length = 2000)
    private String observacoes;

    public AvaliacaoFisica() {
    }

    public Long getId() {
        return id;
    }

    public Aluna getAluna() {
        return aluna;
    }

    public void setAluna(Aluna aluna) {
        this.aluna = aluna;
    }

    public LocalDate getDataAvaliacao() {
        return dataAvaliacao;
    }

    public void setDataAvaliacao(LocalDate dataAvaliacao) {
        this.dataAvaliacao = dataAvaliacao;
    }

    public TipoAvaliacao getTipoAvaliacao() {
        return tipoAvaliacao;
    }

    public void setTipoAvaliacao(TipoAvaliacao tipoAvaliacao) {
        this.tipoAvaliacao = tipoAvaliacao;
    }

    public BigDecimal getPeso() {
        return peso;
    }

    public void setPeso(BigDecimal peso) {
        this.peso = peso;
    }

    public BigDecimal getAltura() {
        return altura;
    }

    public void setAltura(BigDecimal altura) {
        this.altura = altura;
    }

    public BigDecimal getImc() {
        return imc;
    }

    public void setImc(BigDecimal imc) {
        this.imc = imc;
    }

    public BigDecimal getPercentualGordura() {
        return percentualGordura;
    }

    public void setPercentualGordura(BigDecimal percentualGordura) {
        this.percentualGordura = percentualGordura;
    }

    public BigDecimal getCircunferenciaBraco() {
        return circunferenciaBraco;
    }

    public void setCircunferenciaBraco(BigDecimal circunferenciaBraco) {
        this.circunferenciaBraco = circunferenciaBraco;
    }

    public BigDecimal getCircunferenciaPeito() {
        return circunferenciaPeito;
    }

    public void setCircunferenciaPeito(BigDecimal circunferenciaPeito) {
        this.circunferenciaPeito = circunferenciaPeito;
    }

    public BigDecimal getCircunferenciaCintura() {
        return circunferenciaCintura;
    }

    public void setCircunferenciaCintura(BigDecimal circunferenciaCintura) {
        this.circunferenciaCintura = circunferenciaCintura;
    }

    public BigDecimal getCircunferenciaAbdomen() {
        return circunferenciaAbdomen;
    }

    public void setCircunferenciaAbdomen(BigDecimal circunferenciaAbdomen) {
        this.circunferenciaAbdomen = circunferenciaAbdomen;
    }

    public BigDecimal getCircunferenciaQuadril() {
        return circunferenciaQuadril;
    }

    public void setCircunferenciaQuadril(BigDecimal circunferenciaQuadril) {
        this.circunferenciaQuadril = circunferenciaQuadril;
    }

    public BigDecimal getCircunferenciaCoxa() {
        return circunferenciaCoxa;
    }

    public void setCircunferenciaCoxa(BigDecimal circunferenciaCoxa) {
        this.circunferenciaCoxa = circunferenciaCoxa;
    }

    public String getObjetivo() {
        return objetivo;
    }

    public void setObjetivo(String objetivo) {
        this.objetivo = objetivo;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }
}