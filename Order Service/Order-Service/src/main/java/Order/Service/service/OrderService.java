package Order.Service.service;


import Order.Service.dto.OrderRequest;
import Order.Service.entity.Order;
import Order.Service.feign.ProductClient;
import Order.Service.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository repository;
    private final ProductClient productClient;

    public OrderService(OrderRepository repository, ProductClient productClient) {
        this.repository = repository;
        this.productClient = productClient;
    }

    public Order placeOrder(OrderRequest orderRequest, String username) {
        try {
            // Reduce stock in Product Service
            productClient.reduceStock(orderRequest.getProductId(), orderRequest.getQuantity());

            // Fetch product details
            var product = (java.util.Map<?, ?>) productClient.getProduct(orderRequest.getProductId());
            double price = Double.parseDouble(product.get("price").toString());

            Order order = new Order();
            order.setProductId(orderRequest.getProductId());
            order.setQuantity(orderRequest.getQuantity());
            order.setTotalPrice(price * orderRequest.getQuantity());
            order.setUsername(username);
            order.setStatus("CONFIRMED");

            return repository.save(order);
        } catch (Exception e) {
            // If stock fails, mark order failed
            Order order = new Order();
            order.setProductId(orderRequest.getProductId());
            order.setQuantity(orderRequest.getQuantity());
            order.setUsername(username);
            order.setStatus("FAILED");
            return repository.save(order);
        }
    }

    public List<Order> getUserOrders(String username) {
        return repository.findByUsername(username);
    }
}