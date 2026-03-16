package xs1.payment;

public class VNPayPayment implements PaymentMethod {

    @Override
    public void pay(double amount) {
        System.out.println("Thanh toán VNPay: " + amount);
    }
}
