// contrato comun para toda modalidad
public interface Payment {
    // retorna lo cobrado ahora sin excepciones
    long pay(long amountCents);
}
