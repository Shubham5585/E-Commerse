package Product_Service.controller;

import Product_Service.entity.Product;
import Product_Service.services.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        return service.addProduct(product);
    }

    @PostMapping("/Lists")
    public List<Product> addProductList(@RequestBody List<Product> product) {
        return service.addProducts(product);
    }


    @GetMapping
    public List<Product> getAllProducts() {
        return service.getAllProducts();
    }

    @GetMapping("/{id}")
    public Product getProduct(@PathVariable Long id) {
        return service.getProductById(id);
    }

    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id, @RequestBody Product product) {
        return service.updateProduct(id, product);
    }

    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id) {
        service.deleteProduct(id);
        return "Product deleted successfully";
    }

    @PutMapping("/{id}/reduce-stock")
    public String reduceStock(@PathVariable Long id, @RequestParam int quantity) {
        service.reduceStock(id, quantity);
        return "Stock reduced successfully";
    }
}
