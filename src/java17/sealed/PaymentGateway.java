package java17.sealed;

public sealed interface PaymentGateway permits CreditCard,UPI{
    String processPayment(PaymentDetails paymentDetails);
}
