package Order.Service.feign;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "product-service", url = "http://localhost:8186/products")
public interface ProductClient {

    @PutMapping("/{id}/reduce-stock")
    String reduceStock(@PathVariable("id") Long id, @RequestParam("quantity") int quantity);

    @GetMapping("/{id}")
    Object getProduct(@PathVariable("id") Long id);
}