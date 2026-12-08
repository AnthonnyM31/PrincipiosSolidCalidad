// escenarios adicionales de los principios solid
public class SolidScenariosTest {
    private static int passed;
    private static void check(String name, boolean condition) {
        if (!condition) throw new AssertionError(name);
        passed++;
        System.out.println("PASS: " + name);
    }
    public static void main(String[] args) {
        discountScenarios();
        System.out.println("Passed: " + passed);
    }

    // ocp descuento vip sin tocar calculadora
    private static void discountScenarios() {
        DiscountCalculator calculator = new DiscountCalculator(DiscountPolicies.standard());
        check("VIP discount", calculator.finalAmount(new Order("V1", 10000, "VIP")) == 8000);
        check("Regular discount unchanged",
                calculator.finalAmount(new Order("V2", 10000, "REGULAR")) == 9500);
        check("Premium discount unchanged",
                calculator.finalAmount(new Order("V3", 20000, "PREMIUM")) == 18000);
        check("No discount unchanged",
                calculator.finalAmount(new Order("V4", 10000, "OTHER")) == 10000);
        OrderService service = new OrderService();
        check("VIP processed order",
                service.processOrder(new Order("V5", 10000, "VIP"), new CreditCardPayment()) == 8000);
    }
}
