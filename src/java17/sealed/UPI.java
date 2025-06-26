package java17.sealed;

public final class UPI implements PaymentGateway {
    @Override
    public String processPayment(PaymentDetails paymentDetails) {
        return paymentDetails.type()+" processed";
    }
}
