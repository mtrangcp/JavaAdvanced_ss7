package xs1;

import xs1.model.Order;
import xs1.model.OrderItem;

public class InvoiceGenerator {
    public void printInvoice(Order order, double finalAmount){

        System.out.println("=== HÓA ĐƠN ===");
        System.out.println("Khách: "+order.getCustomer().getName());

        for(OrderItem item : order.getItems()){
            System.out.println(item.getProduct().getName()
                    +" - SL: "+item.getQuantity()
                    +" - Giá: "+item.getProduct().getPrice()
                    +" - Thành tiền: "+item.getTotal());
        }

        System.out.println("Cần thanh toán: "+finalAmount);
    }
}
