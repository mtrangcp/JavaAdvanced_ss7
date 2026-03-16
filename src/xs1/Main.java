package xs1;

import xs1.discount.DiscountStrategy;
import xs1.discount.PercentageDiscount;
import xs1.model.Customer;
import xs1.model.Order;
import xs1.model.OrderItem;
import xs1.model.Product;
import xs1.notification.EmailNotification;
import xs1.notification.NotificationService;
import xs1.payment.CreditCardPayment;
import xs1.payment.PaymentMethod;
import xs1.repository.FileOrderRepository;
import xs1.repository.OrderRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static List<Product> products = new ArrayList<>();
    static List<Customer> customers = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        OrderRepository repo = new FileOrderRepository();
        NotificationService notify = new EmailNotification();

        OrderService orderService = new OrderService(repo,notify);

        while(true){

            System.out.println("\n1. Thêm sản phẩm");
            System.out.println("2. Thêm khách hàng");
            System.out.println("3. Tạo đơn hàng");
            System.out.println("4. Xem đơn hàng");
            System.out.println("5. Tính doanh thu");
            System.out.println("0. Thoát");

            int choice = sc.nextInt();

            switch(choice){

                case 1:
                    Product p = new Product("SP01","Laptop",15000000,"Điện tử");
                    products.add(p);
                    System.out.println("Đã thêm sản phẩm "+p.getId());
                    break;

                case 2:
                    Customer c = new Customer("Nguyễn Văn A","a@example.com","0123456789");
                    customers.add(c);
                    System.out.println("Đã thêm khách hàng");
                    break;

                case 3:

                    Customer cus = customers.get(0);

                    Order order = new Order("ORD001",cus);
                    order.addItem(new OrderItem(products.get(0),1));

                    DiscountStrategy discount = new PercentageDiscount(10);
                    PaymentMethod payment = new CreditCardPayment();

                    orderService.createOrder(order,discount,payment);

                    break;

                case 4:

                    for(Order o:orderService.getOrders()){
                        System.out.println(o.getId()+" - "
                                +o.getCustomer().getName()+" - "
                                +o.getTotal());
                    }
                    break;

                case 5:

                    double revenue = 0;

                    for(Order o:orderService.getOrders()){
                        revenue += o.getTotal();
                    }

                    System.out.println("Tổng doanh thu: "+revenue);
                    break;

                case 0:
                    return;
            }
        }

    }
}
