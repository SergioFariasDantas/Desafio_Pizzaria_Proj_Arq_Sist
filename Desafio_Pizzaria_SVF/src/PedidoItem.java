import java.math.BigDecimal;
import java.util.Objects;

public class PedidoItem {
    private final Pizza pizza;
    private int quantidade;

    public PedidoItem(Pizza pizza, int quantidade) {
        if (quantidade <= 0) throw new IllegalArgumentException("Quantidade deve ser > 0");
        this.pizza = Objects.requireNonNull(pizza);
        this.quantidade = quantidade;
    }

    public Pizza getPizza() { return pizza; }
    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) {
        if (quantidade <= 0) throw new IllegalArgumentException("Quantidade deve ser > 0");
        this.quantidade = quantidade;
    }

    public BigDecimal getSubtotal() {
        return pizza.getValor().multiply(BigDecimal.valueOf(quantidade));
    }

    @Override
    public String toString() {
        return String.format("%dx %-12s | R$ %s", quantidade, pizza.getNome(), getSubtotal().setScale(2));
    }
}
