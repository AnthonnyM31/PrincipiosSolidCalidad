import java.util.HashMap;
import java.util.Map;

// repositorio en memoria con mapa
public class MemoryOrderRepository implements OrderRepository {
    private final Map<String, Order> orders = new HashMap<>();
    @Override
    public void save(Order order) { orders.put(order.getId(), order); }
    @Override
    public Order find(String id) { return orders.get(id); }
}
