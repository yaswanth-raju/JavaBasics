package java17.sealed;

public final class CreditCard implements PaymentGateway  {

    @Override
    public String processPayment(PaymentDetails paymentDetails) {

        return "Payemnt done with "+paymentDetails.type();
    }
}
