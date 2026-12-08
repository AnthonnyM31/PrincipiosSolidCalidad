// coordina el procesamiento de pedidos
public class OrderService {
    private final OrderRepository repository;
    private final DiscountCalculator discounts;
    private final InvoiceGenerator invoices;
    private final OrderConfirmationNotifier notifier;

    // dependencias recibidas desde el exterior
    public OrderService(OrderRepository repository, DiscountCalculator discounts,
                        InvoiceGenerator invoices, OrderConfirmationNotifier notifier) {
        this.repository = repository;
        this.discounts = discounts;
        this.invoices = invoices;
        this.notifier = notifier;
    }
    public long processOrder(Order order, Payment payment) {
        long amount = discounts.finalAmount(order);
        long collected = payment.pay(amount);
        repository.save(order);
        System.out.println(invoices.generate(order, amount, collected));
        notifier.notifyConfirmation(order);
        return collected;
    }
    public Order findOrder(String id) { return repository.find(id); }
}
