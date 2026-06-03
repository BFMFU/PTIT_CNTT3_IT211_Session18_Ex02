package app.product.ex02.controller;

import app.product.ex02.model.entity.Product;
import app.product.ex02.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {
	@Autowired
	private ProductService productService;
	@GetMapping
	public List<Product> findAll() {
		return productService.getAll();
	}

	@PostMapping
	@PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
	public Product createProduct(@RequestBody Product product) {
		return productService.addNew(product);
	}
	@PutMapping("{id}")
	@PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
	public Product updateProduct(@PathVariable Long id, @RequestBody Product product) {
		return productService.update(id, product);
	}
	@DeleteMapping("{id}")
	@PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
	public void deleteProduct(@PathVariable Long id) {
		productService.deleteById(id);
	}
}

