import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;

public class Cardapio {
    private final LinkedHashMap<Integer, Pizza> itens = new LinkedHashMap<>(); // mantém ordem de inserção

    public void adicionarPizza(Pizza pizza) {
        itens.put(pizza.getId(), pizza);
    }

    public Pizza getPizzaById(int id) { return itens.get(id); }

    public Collection<Pizza> getPizzas() { return Collections.unmodifiableCollection(itens.values()); }

    public void listarCardapio() {
        System.out.println("\n===== CARDÁPIO =====");
        if (itens.isEmpty()) {
            System.out.println("(vazio)");
            return;
        }
        itens.values().forEach(System.out::println);
    }
}
