package app.product.ex02.service;

import app.product.ex02.model.entity.Product;

import java.util.List;

public interface ProductService {
	List<Product> getAll();
	Product addNew(Product product);
	Product update(Long id, Product product);
	void deleteById(Long id);
}
