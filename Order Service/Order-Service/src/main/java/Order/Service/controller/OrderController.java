package Order.Service.controller;
import Order.Service.dto.OrderRequest;
import Order.Service.entity.Order;
import Order.Service.service.OrderService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping("/placeholder")
    public Order placeOrder(@RequestBody OrderRequest request, HttpServletRequest httpRequest) {
        String username = (String) httpRequest.getAttribute("username"); // From JWT filter
        return service.placeOrder(request, username);
    }

    @GetMapping("/userorderdetails")
    public List<Order> getUserOrders(HttpServletRequest httpRequest) {
        String username = (String) httpRequest.getAttribute("username");
        return service.getUserOrders(username);
    }
}