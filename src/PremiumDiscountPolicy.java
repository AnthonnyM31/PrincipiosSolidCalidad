// descuento del diez por ciento
public class PremiumDiscountPolicy implements DiscountPolicy {
    @Override
    public boolean appliesTo(Order order) {
        return "PREMIUM".equals(order.getCustomerType());
    }
    @Override
    public int percentage() { return 10; }
}
