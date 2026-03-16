package gioi1;

public class Main {
    public static void main(String[] args) {
        PaymentProcessor paymentProcessor = new PaymentProcessor();
        PaymentMethod momo = new MomoPayment();
        paymentProcessor.processPayment(momo);

        PaymentMethod creditCard = new CreditCardPayment();
        paymentProcessor.processPayment(creditCard);

        PaymentMethod cod = new CODPayment();
        paymentProcessor.processPayment(cod);


    }
}