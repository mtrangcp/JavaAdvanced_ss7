package xs2;

import xs2.factory.MobileFactory;
import xs2.factory.POSFactory;
import xs2.factory.SalesChannelFactory;
import xs2.factory.WebsiteFactory;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Chọn kênh bán");
        System.out.println("1. Website");
        System.out.println("2. Mobile App");
        System.out.println("3. POS");

        int choice = sc.nextInt();

        SalesChannelFactory factory = null;

        if(choice == 1){
            factory = new WebsiteFactory();
            System.out.println("Bạn đã chọn kênh Website");
        }
        else if(choice == 2){
            factory = new MobileFactory();
            System.out.println("Bạn đã chọn kênh Mobile App");
        }
        else if(choice == 3){
            factory = new POSFactory();
            System.out.println("Bạn đã chọn kênh POS");
        }

        OrderService service = new OrderService(factory);

        service.createOrder(15000000);

    }
}
