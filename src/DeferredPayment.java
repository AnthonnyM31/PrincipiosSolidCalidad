// pago diferido no cobra hoy
public class DeferredPayment implements Payment {
    @Override
    public long pay(long amountCents) { return 0; }
}
