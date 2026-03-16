package xs2.factory;

import xs2.discount.DiscountStrategy;
import xs2.discount.POSDiscount;
import xs2.notification.NotificationService;
import xs2.notification.PrintInvoice;
import xs2.payment.CODPayment;
import xs2.payment.PaymentMethod;

public class POSFactory implements SalesChannelFactory{
    @Override
    public DiscountStrategy createDiscountStrategy() {
        return new POSDiscount();
    }

    @Override
    public PaymentMethod createPaymentMethod() {
        return new CODPayment();
    }

    @Override
    public NotificationService createNotificationService() {
        return new PrintInvoice();
    }
}
