package project.product.management.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import project.product.management.entity.Product;
import project.product.management.repository.ProductRepository;

@Service
public class ProductServiceImplementation implements ProductService{


	ProductRepository repo;
	
	public ProductServiceImplementation(ProductRepository repo) {
		super();
		this.repo = repo;
	}

	@Override
	public String addProduct(Product prod) {

		repo.save(prod);
		
		return "Product added successfully";
	}

	@Override
	public String updateProduct(Product prod) {

		repo.save(prod);
		
		return "Product Updated Successfully";
	}

	@Override
	public String deleteProduct(Long prodId) {

		repo.deleteById(prodId);
		return "Product Deleted Successfully";
	}

	@Override
	public Product viewProduct(Long prodId) {

		return repo.findById(prodId).get();
	
	}

	@Override
	public List<Product> viewAlleProducts() {

		
		return repo.findAll();
	}

}
