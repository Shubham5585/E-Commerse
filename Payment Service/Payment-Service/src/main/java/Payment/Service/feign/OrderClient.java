package Payment.Service.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "order-service", url = "http://localhost:8186/orders")
public interface OrderClient {

    @GetMapping("/{orderId}")
    Object getOrderById(@PathVariable("orderId") Long orderId);

    // Later we can add an endpoint in Order Service to update order payment status
}