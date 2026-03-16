package xs1;

import xs1.discount.DiscountStrategy;
import xs1.model.Order;
import xs1.notification.NotificationService;
import xs1.payment.PaymentMethod;
import xs1.repository.OrderRepository;

import java.util.List;

public class OrderService {
    private OrderRepository orderRepository;
    private NotificationService notificationService;

    public OrderService(OrderRepository repo,NotificationService notify){
        this.orderRepository = repo;
        this.notificationService = notify;
    }

    public void createOrder(Order order,
                            DiscountStrategy discount,
                            PaymentMethod payment){

        double total = order.getTotal();
        double finalAmount = discount.applyDiscount(total);

        payment.pay(finalAmount);

        orderRepository.save(order);

        notificationService.send(
                "Đơn hàng "+order.getId()+" đã được tạo",
                order.getCustomer().getEmail());
    }

    public List<Order> getOrders(){
        return orderRepository.findAll();
    }
}
