package xs2.notification;

public class PushNotification implements NotificationService{
    @Override
    public void notifyCustomer(String message) {
        System.out.println("Gửi push notification: Đơn hàng thành công");
    }
}
