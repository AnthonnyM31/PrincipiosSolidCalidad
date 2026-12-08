// escenarios adicionales de los principios solid
public class SolidScenariosTest {
    private static int passed;
    private static void check(String name, boolean condition) {
        if (!condition) throw new AssertionError(name);
        passed++;
        System.out.println("PASS: " + name);
    }

    // arma el servicio con repositorio dado
    private static OrderService newService(OrderRepository repository) {
        return new OrderService(repository,
                new DiscountCalculator(DiscountPolicies.standard()),
                new InvoiceGenerator(),
                new OrderConfirmationNotifier(new EmailNotification()));
    }
    public static void main(String[] args) {
        discountScenarios();
        paymentScenarios();
        invoiceScenarios();
        notificationScenarios();
        injectionScenarios();
        repositoryScenarios("Memory repository", new MemoryOrderRepository());
        repositoryScenarios("List repository", new ListOrderRepository());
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
        OrderService service = newService(new MemoryOrderRepository());
        check("VIP processed order",
                service.processOrder(new Order("V5", 10000, "VIP"), new CreditCardPayment()) == 8000);
    }

    // lsp ambos pagos cumplen el contrato
    private static void paymentScenarios() {
        Payment[] payments = { new CreditCardPayment(), new DeferredPayment() };
        long[] amounts = { 1, 9500, 18000 };
        boolean contractRespected = true;
        for (Payment payment : payments) {
            for (long amount : amounts) {
                long collected = payment.pay(amount);
                if (collected < 0 || collected > amount) contractRespected = false;
            }
        }
        check("Payment contract respected", contractRespected);
        check("Immediate payment collects full amount", new CreditCardPayment().pay(9500) == 9500);
        check("Deferred payment collects nothing now", new DeferredPayment().pay(18000) == 0);
        OrderService service = newService(new MemoryOrderRepository());
        check("Immediate payment through service",
                service.processOrder(new Order("P1", 10000, "REGULAR"), new CreditCardPayment()) == 9500);
        check("Deferred payment through service",
                service.processOrder(new Order("P2", 20000, "PREMIUM"), new DeferredPayment()) == 0);
    }

    // srp formato de factura se conserva
    private static void invoiceScenarios() {
        InvoiceGenerator invoices = new InvoiceGenerator();
        check("Immediate invoice format",
                invoices.generate(new Order("A01", 10000, "REGULAR"), 9500, 9500)
                        .equals("INVOICE A01 | total cents=9500 | collected cents=9500"));
        check("Deferred invoice format",
                invoices.generate(new Order("A02", 20000, "PREMIUM"), 18000, 0)
                        .equals("INVOICE A02 | total cents=18000 | collected cents=0"));
    }

    // isp correo solo con lo necesario
    private static void notificationScenarios() {
        CapturingEmailSender sender = new CapturingEmailSender();
        new OrderConfirmationNotifier(sender).notifyConfirmation(new Order("N1", 10000, "REGULAR"));
        check("Confirmation email message", "Order confirmed: N1".equals(sender.lastMessage));
        EmailSender realSender = new EmailNotification();
        new OrderConfirmationNotifier(realSender).notifyConfirmation(new Order("N2", 10000, "REGULAR"));
        Class<?>[] contracts = EmailNotification.class.getInterfaces();
        check("Email notification implements only EmailSender",
                contracts.length == 1 && contracts[0] == EmailSender.class);
    }

    // dip servicio usa repositorio inyectado
    private static void injectionScenarios() {
        OrderRepository repository = new MemoryOrderRepository();
        OrderService service = newService(repository);
        Order order = new Order("D1", 10000, "REGULAR");
        service.processOrder(order, new CreditCardPayment());
        check("Service uses injected repository", repository.find("D1") == order);
    }

    // dip mismo flujo con cualquier repositorio
    private static void repositoryScenarios(String label, OrderRepository repository) {
        OrderService service = newService(repository);
        Order regular = new Order("R1", 10000, "REGULAR");
        Order premium = new Order("R2", 20000, "PREMIUM");
        check(label + " immediate payment",
                service.processOrder(regular, new CreditCardPayment()) == 9500);
        check(label + " deferred payment",
                service.processOrder(premium, new DeferredPayment()) == 0);
        check(label + " stored regular order", service.findOrder("R1") == regular);
        check(label + " stored deferred order", service.findOrder("R2") == premium);
        check(label + " unknown order", service.findOrder("missing") == null);
        Order replacement = new Order("R1", 30000, "VIP");
        service.processOrder(replacement, new CreditCardPayment());
        check(label + " replaces order with same id", service.findOrder("R1") == replacement);
    }

    // guarda el ultimo mensaje enviado
    private static class CapturingEmailSender implements EmailSender {
        private String lastMessage;
        @Override
        public void sendEmail(String message) { lastMessage = message; }
    }
}
