// descuento del veinte por ciento
public class VipDiscountPolicy implements DiscountPolicy {
    @Override
    public boolean appliesTo(Order order) {
        return "VIP".equals(order.getCustomerType());
    }
    @Override
    public int percentage() { return 20; }
}
