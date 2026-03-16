package xs2.notification;

public class PrintInvoice implements NotificationService{
    @Override
    public void notifyCustomer(String message) {
        System.out.println("In hóa đơn giấy");
    }
}
