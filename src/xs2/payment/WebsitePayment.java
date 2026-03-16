package xs2.payment;

import xs2.discount.DiscountStrategy;

public class WebsitePayment implements PaymentMethod {

    @Override
    public void pay(double amount) {
        System.out.println("Xử lý thanh toán thẻ tín dụng qua cổng thanh toán online");
    }
}
