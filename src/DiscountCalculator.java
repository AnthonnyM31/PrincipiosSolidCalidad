import java.util.ArrayList;
import java.util.List;

// aplica la primera politica que corresponda
public class DiscountCalculator {
    private final List<DiscountPolicy> policies;

    public DiscountCalculator(List<DiscountPolicy> policies) {
        this.policies = new ArrayList<>(policies);
    }
    public long finalAmount(Order order) {
        int percentage = 0;
        for (DiscountPolicy policy : policies) {
            if (policy.appliesTo(order)) {
                percentage = policy.percentage();
                break;
            }
        }
        return order.getTotalCents() - order.getTotalCents() * percentage / 100;
    }
}
