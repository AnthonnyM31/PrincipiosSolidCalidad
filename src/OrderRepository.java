// abstraccion de almacenamiento de pedidos
public interface OrderRepository {
    void save(Order order);
    // retorna null si no existe
    Order find(String id);
}
