package app.product.ex02.service.impl;

import app.product.ex02.model.entity.Product;
import app.product.ex02.repository.ProductRepository;
import app.product.ex02.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImpl  implements ProductService {
	@Autowired
	private ProductRepository productRepository;
	@Override
	public List<Product> getAll() {
		return  productRepository.findAll() ;
	}

	@Override
	public Product addNew(Product product) {
		return productRepository.save(product);
	}

	@Override
	public Product update(Long id, Product product) {
		Optional<Product> optional = productRepository.findById(id);
		if(optional.isPresent()) {
			return productRepository.save(product);
		}
		throw new RuntimeException("Product not found with id: " + id);
	}

	@Override
	public void deleteById(Long id) {
		Optional<Product> optional = productRepository.findById(id);
		if(optional.isPresent()) {
			productRepository.deleteById(id);
		} else {
			throw new RuntimeException("Product not found with id: " + id);
		}
	}
}
