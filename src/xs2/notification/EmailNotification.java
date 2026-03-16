package xs2.notification;

public class EmailNotification implements NotificationService{
    @Override
    public void notifyCustomer(String message) {
        System.out.println("Gửi email xác nhận");
    }
}
