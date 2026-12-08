import java.util.ArrayList;
import java.util.List;

// repositorio alternativo en memoria con lista
public class ListOrderRepository implements OrderRepository {
    private final List<Order> orders = new ArrayList<>();

    @Override
    public void save(Order order) {
        for (int i = 0; i < orders.size(); i++) {
            if (orders.get(i).getId().equals(order.getId())) {
                orders.set(i, order);
                return;
            }
        }
        orders.add(order);
    }
    @Override
    public Order find(String id) {
        for (Order order : orders) {
            if (order.getId().equals(id)) return order;
        }
        return null;
    }
}
