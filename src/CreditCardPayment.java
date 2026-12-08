// pago inmediato cobra el total
public class CreditCardPayment implements Payment {
    @Override
    public long pay(long amountCents) { return amountCents; }
}
