package java17.sealed;

public class PurchaseProduct {
    public static void main(String[] args) {
        PaymentGateway gateway=new CreditCard();
        PaymentDetails pamentDetails=new PaymentDetails("Axis Card",234);

        gateway.processPayment(pamentDetails);

    }
}
