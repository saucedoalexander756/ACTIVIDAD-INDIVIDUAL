package payment;

public class PaymentProcessor {

    private PaymentMethod paymentMethod;

    public PaymentProcessor(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public void process(double amount) {
        System.out.println("Intentando procesar el pago...");

        if (paymentMethod.pay(amount)) {
            System.out.println("Pago realizado con éxito.\n");
        } else {
            System.out.println("Error al procesar el pago.\n");
        }
    }
}

