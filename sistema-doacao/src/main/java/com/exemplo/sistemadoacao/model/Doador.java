import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "doadores")
public class Doador extends Usuario {

    // Disponibilidade do doador
    private boolean disponivel = true;

    // Histórico de doações (relacionamento OneToMany)
    @OneToMany(mappedBy = "doador", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Doacao> historicoDoacoes = new ArrayList<>();

    // Construtor padrão obrigatório para JPA
    public Doador() {}

    public Doador(String nome, String email) {
        super(nome, email);
    }

    // Getters e Setters
    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    public List<Doacao> getHistoricoDoacoes() {
        return historicoDoacoes;
    }

    public void setHistoricoDoacoes(List<Doacao> historicoDoacoes) {
        this.historicoDoacoes = historicoDoacoes;
    }

    // Método para adicionar uma doação ao histórico
    public void registrarDoacao(Doacao doacao) {
        doacao.setDoador(this); // garante o relacionamento bidirecional
        this.historicoDoacoes.add(doacao);
    }
}
