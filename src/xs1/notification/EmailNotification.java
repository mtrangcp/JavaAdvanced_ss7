package xs1.notification;

public class EmailNotification implements NotificationService {
    @Override
    public void send(String message, String recipient) {
        System.out.println("Đã gửi email xác nhận");
    }
}
