package kha2;

public class Main {
    public static void main(String[] args) {
        double total = 1000000;

        System.out.println("Đơn hàng: tổng tiền 1.000.000, áp dụng PercentageDiscount 10%");
        OrderCalculator c1 = new OrderCalculator(new PercentageDiscount(10));
        System.out.println("Số tiền sau giảm: " + (int)c1.calculate(total));

        System.out.println("\nĐơn hàng: tổng tiền 1.000.000, áp dụng FixedDiscount 50.000");
        OrderCalculator c2 = new OrderCalculator(new FixedDiscount(50000));
        System.out.println("Số tiền sau giảm: " + (int)c2.calculate(total));

        System.out.println("\nĐơn hàng: tổng tiền 1.000.000, áp dụng NoDiscount");
        OrderCalculator c3 = new OrderCalculator(new NoDiscount());
        System.out.println("Số tiền sau giảm: " + (int)c3.calculate(total));

        System.out.println("\nThêm HolidayDiscount 15% (không sửa code cũ)");
        OrderCalculator c4 = new OrderCalculator(new HolidayDiscount());
        System.out.println("Số tiền sau giảm: " + (int)c4.calculate(total));
    }
}
