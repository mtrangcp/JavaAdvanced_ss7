package xs2.discount;

public class POSDiscount implements DiscountStrategy{
    @Override
    public double applyDiscount(double total) {
        System.out.println("Áp dụng giảm giá cho thành viên tại cửa hàng");
        return total * 0.95;
    }
}
