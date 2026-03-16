package xs1.discount;

public class HolidayDiscount implements DiscountStrategy {
    @Override
    public double applyDiscount(double total){
        return total * 0.85;
    }

}
