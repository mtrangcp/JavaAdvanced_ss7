package gioi1;

public class MomoPayment implements EWalletPayable{
    @Override
    public void process() {
        System.out.println("Xử lý thanh toán MoMo: 750000 - Thành công");
    }
}
