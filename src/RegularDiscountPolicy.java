// descuento del cinco por ciento
public class RegularDiscountPolicy implements DiscountPolicy {
    @Override
    public boolean appliesTo(Order order) {
        return "REGULAR".equals(order.getCustomerType());
    }
    @Override
    public int percentage() { return 5; }
}
