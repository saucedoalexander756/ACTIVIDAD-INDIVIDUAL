package payment;

public class Main {
    public static void main(String[] args) {

        //Inyección de dependencia: Pago con Tarjeta
        PaymentProcessor processorCard = new PaymentProcessor(new CardPayment());
        processorCard.process(250.0);

        //Inyección de dependencia: Pago con PayPal
        PaymentProcessor processorPaypal = new PaymentProcessor(new PaypalPayment());
        processorPaypal.process(450.0);
    }
}

