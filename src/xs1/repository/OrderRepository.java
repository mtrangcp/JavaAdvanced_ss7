package xs1.repository;

import xs1.model.Order;
import java.util.List;

public interface OrderRepository {
    void save(Order order);

    List<Order> findAll();
}
