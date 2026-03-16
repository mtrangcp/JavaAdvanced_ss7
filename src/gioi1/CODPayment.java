package gioi1;

public class CODPayment implements CODPayable{
    @Override
    public void process() {
        System.out.println("Xử lý thanh toán COD: 500000 - Thành công");
    }
}
