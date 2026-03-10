package sn.isi.l3gl.api.product_api;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sn.isi.l3gl.core.product_core.Product;
import sn.isi.l3gl.core.product_core.ProductService;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // POST /api/products -> createProduct()
    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        Product saved = productService.createProduct(product);
        return ResponseEntity.ok(saved);
    }

    // GET /api/products -> listProducts()
    @GetMapping
    public ResponseEntity<List<Product>> listProducts() {
        List<Product> products = productService.listProducts();
        return ResponseEntity.ok(products);
    }

    // PUT /api/products/{id} -> updateQuantity()
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateQuantity(@PathVariable Long id, @RequestParam("quantity") int quantity) {
        Product updated = productService.updateQuantity(id, quantity);
        return ResponseEntity.ok(updated);
    }

    // GET /api/products/low-stock/count -> countLowStockProducts()
    @GetMapping("/low-stock/count")
    public ResponseEntity<Long> countLowStockProducts(@RequestParam(name = "threshold", defaultValue = "5") int threshold) {
        long count = productService.countLowStockProducts(threshold);
        return ResponseEntity.ok(count);
    }
}

