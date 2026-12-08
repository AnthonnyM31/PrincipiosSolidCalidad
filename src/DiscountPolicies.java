import java.util.ArrayList;
import java.util.List;

// lista unica de politicas disponibles
public final class DiscountPolicies {
    private DiscountPolicies() { }

    public static List<DiscountPolicy> standard() {
        List<DiscountPolicy> policies = new ArrayList<>();
        policies.add(new RegularDiscountPolicy());
        policies.add(new PremiumDiscountPolicy());
        policies.add(new VipDiscountPolicy());
        return policies;
    }
}
