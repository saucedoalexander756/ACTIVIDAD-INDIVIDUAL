package payment;

public class PaypalPayment implements PaymentMethod {

    @Override
    public boolean pay(double amount) {
        System.out.println("Procesando pago con PAYPAL por $" + amount);
        return true;
    }
}

