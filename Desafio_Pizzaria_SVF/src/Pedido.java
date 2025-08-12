import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Pedido {
    private final Cliente cliente;
    private final List<PedidoItem> itens = new ArrayList<>();

    public Pedido(Cliente cliente) {
        this.cliente = Objects.requireNonNull(cliente);
    }

    public Cliente getCliente() { return cliente; }
    public List<PedidoItem> getItens() { return Collections.unmodifiableList(itens); }

    public boolean adicionarItem(Cardapio cardapio, int pizzaId, int quantidade) {
        Pizza pizza = cardapio.getPizzaById(pizzaId);
        if (pizza == null) return false;

        for (PedidoItem item : itens) {
            if (item.getPizza().getId() == pizzaId) {
                item.setQuantidade(item.getQuantidade() + quantidade);
                return true;
            }
        }
        itens.add(new PedidoItem(pizza, quantidade));
        return true;
    }

    public BigDecimal getTotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (PedidoItem item : itens) {
            total = total.add(item.getSubtotal());
        }
        return total;
    }

    public void imprimirResumo() {
        System.out.println("\n===== RESUMO DO PEDIDO =====");
        System.out.println("Cliente: " + cliente.getNome() + " | CPF: " + cliente.getCpf());
        if (itens.isEmpty()) {
            System.out.println("(sem itens)");
        } else {
            for (PedidoItem it : itens) System.out.println(it);
            System.out.println("---------------------------");
            System.out.println("TOTAL: R$ " + getTotal().setScale(2));
        }
    }
}
