package xs2;

import xs2.discount.DiscountStrategy;
import xs2.factory.SalesChannelFactory;
import xs2.notification.NotificationService;
import xs2.payment.PaymentMethod;

public class OrderService {
    private DiscountStrategy discount;
    private PaymentMethod payment;
    private NotificationService notification;

    public OrderService(SalesChannelFactory factory){

        discount = factory.createDiscountStrategy();
        payment = factory.createPaymentMethod();
        notification = factory.createNotificationService();

    }

    public void createOrder(double total){

        double finalAmount = discount.applyDiscount(total);

        payment.pay(finalAmount);

        notification.notifyCustomer("Đơn hàng thành công");

    }
}
