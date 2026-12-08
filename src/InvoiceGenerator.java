// genera el texto de la factura
public class InvoiceGenerator {
    public String generate(Order order, long amount, long collected) {
        return "INVOICE " + order.getId() + " | total cents=" + amount
                + " | collected cents=" + collected;
    }
}
