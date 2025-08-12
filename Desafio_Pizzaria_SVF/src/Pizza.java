import java.math.BigDecimal;
import java.util.Objects;

public class Pizza {
    private final int id;
    private final String nome;
    private final BigDecimal valor; // BigDecimal para dinheiro
    private final String descricao;

    public Pizza(int id, String nome, double valor, String descricao) {
        this.id = id;
        this.nome = Objects.requireNonNull(nome);
        this.valor = BigDecimal.valueOf(valor);
        this.descricao = Objects.requireNonNull(descricao);
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public BigDecimal getValor() { return valor; }
    public String getDescricao() { return descricao; }

    @Override
    public String toString() {
        return String.format("ID: %d | %-12s | R$ %s | %s", id, nome, valor.setScale(2), descricao);
    }
}
