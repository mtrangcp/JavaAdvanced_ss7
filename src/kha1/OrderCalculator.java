package kha1;

public class OrderCalculator {
    public double calculateTotal(Order order) {
        double total = 0;

        for (Product p : order.items.keySet()) {
            int qty = order.items.get(p);
            total += p.price * qty;
        }

        return total;
    }
}
