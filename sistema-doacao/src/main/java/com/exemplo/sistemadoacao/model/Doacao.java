import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "doacoes")
public class Doacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate data;
    private String tipoSanguineo;
    private int quantidade; // em ml

    @ManyToOne
    @JoinColumn(name = "doador_id")
    private Doador doador;

    public Doacao() {}

    public Doacao(LocalDate data, String tipoSanguineo, int quantidade) {
        this.data = data;
        this.tipoSanguineo = tipoSanguineo;
        this.quantidade = quantidade;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public String getTipoSanguineo() {
        return tipoSanguineo;
    }

    public void setTipoSanguineo(String tipoSanguineo) {
        this.tipoSanguineo = tipoSanguineo;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public Doador getDoador() {
        return doador;
    }

    public void setDoador(Doador doador) {
        this.doador = doador;
    }

    @Override
    public String toString() {
        return "Data: " + data + ", Tipo Sanguíneo: " + tipoSanguineo + ", Quantidade: " + quantidade + "ml";
    }
}
