package xs2.discount;

public class MobileDiscount implements DiscountStrategy{
    @Override
    public double applyDiscount(double total) {
        System.out.println("Áp dụng giảm giá 15% cho lần đầu");
        return total * 0.85;
    }
}
