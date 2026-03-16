package gioi1;

public class CreditCardPayment implements CardPayable{
    @Override
    public void process() {
        System.out.println("Xử lý thanh toán thẻ tín dụng: 1000000 - Thành công");
    }
}
