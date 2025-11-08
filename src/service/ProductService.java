package service;

import dto.SaveProductRequest;
import entity.Product;

import java.util.List;

public interface ProductService {
    public List<Product> findAll();

    public List<Product> filterProducts(String category, String containsName, Double minPrice, Double maxPrice);

    public Product findById(String id);

    public void update(String id, Product product);

    public void save(SaveProductRequest saveProductDto);

    public void delete(String id);
}
