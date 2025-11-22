package payment;

public class CardPayment implements PaymentMethod {

    @Override
    public boolean pay(double amount) {
        System.out.println("Procesando pago con TARJETA por $" + amount);
        return true;
    }
}

