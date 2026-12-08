// politica de descuento por tipo cliente
public interface DiscountPolicy {
    boolean appliesTo(Order order);
    int percentage();
}
