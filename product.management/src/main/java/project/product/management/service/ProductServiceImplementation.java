package project.product.management.service;

import java.util.List;

import org.springframework.stereotype.Service;

import project.product.management.dto.ProductRequestDto;
import project.product.management.entity.Product;
import project.product.management.repository.ProductRepository;

@Service
public class ProductServiceImplementation implements ProductService {

    ProductRepository repo;

    public ProductServiceImplementation(ProductRepository repo) {
        super();
        this.repo = repo;
    }

    @Override
    public String addProduct(Product prod) {

    	Product p = new Product();
    	p.setName(prod.getName());
    	p.setDescription(prod.getDescription());
    	p.setPrice(prod.getPrice());
    	p.setPhotoUrl(prod.getPhotoUrl());
    	
        repo.save(p);

        return "Product added successfully";
    }

    @Override
    public String updateProduct(Product prod) {

        // First check Product ID
        if (prod.getId() == null) {
            return "Product ID is required";
        }

        // Get existing product from database
        Product existingProduct = repo.findById(prod.getId()).orElse(null);

        if (existingProduct == null) {
            return "Product not found";
        }

        // Update Name only if new value is provided
        if (prod.getName() != null &&
            !prod.getName().trim().isEmpty()) {

            existingProduct.setName(prod.getName());
        }

        // Update Description only if new value is provided
        if (prod.getDescription() != null &&
            !prod.getDescription().trim().isEmpty()) {

            existingProduct.setDescription(prod.getDescription());
        }

        // Update Price only if new value is greater than 0
        if (prod.getPrice() > 0) {

            existingProduct.setPrice(prod.getPrice());
        }

        // Update Photo URL only if new value is provided
        if (prod.getPhotoUrl() != null &&
            !prod.getPhotoUrl().trim().isEmpty()) {

            existingProduct.setPhotoUrl(prod.getPhotoUrl());
        }

        // Save the updated product
        repo.save(existingProduct);

        return "Product Updated Successfully";
    }

    @Override
    public String deleteProduct(Long prodId) {

        repo.deleteById(prodId);

        return "Product Deleted Successfully";
    }

    @Override
    public Product viewProduct(Long prodId) {

        return repo.findById(prodId).orElse(null);
    }

    @Override
    public List<Product> viewAlleProducts() {

        return repo.findAll();
    }


	public String addProduct(ProductRequestDto prod) {
		// TODO Auto-generated method stub
		return null;
	}

}