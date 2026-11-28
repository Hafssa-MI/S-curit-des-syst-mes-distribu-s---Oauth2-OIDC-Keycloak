package ma.enset.orderservice.restclients;

import ma.enset.orderservice.model.Product;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(url="http://localhost:8087", name="inventory-service")
public interface InventoryRestClient {
    @GetMapping("/api/products")
 public List<Product> getAllProducts();
}
