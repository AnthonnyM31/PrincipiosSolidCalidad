// coordina el procesamiento de pedidos
public class OrderService {
    private final MemoryOrderRepository repository = new MemoryOrderRepository();
    private final DiscountCalculator discounts =
            new DiscountCalculator(DiscountPolicies.standard());
    private final InvoiceGenerator invoices = new InvoiceGenerator();
    private final OrderConfirmationNotifier notifier =
            new OrderConfirmationNotifier(new EmailNotification());

    public long processOrder(Order order, Payment payment) {
        long amount = discounts.finalAmount(order);
        long collected;
        if (payment instanceof DeferredPayment) {
            collected = 0; // Current business rule: deferred payment is allowed.
        } else {
            collected = payment.pay(amount);
        }
        repository.save(order);
        System.out.println(invoices.generate(order, amount, collected));
        notifier.notifyConfirmation(order);
        return collected;
    }
    public Order findOrder(String id) { return repository.find(id); }
}
