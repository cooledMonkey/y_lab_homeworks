package service;

import dto.SaveProductDto;
import entity.Product;
import exception.ProductNotFoundException;
import utils.ProductFilter;

import java.util.List;
import java.util.Optional;

public interface ProductService {
    public List<Product> findAll();

    public List<Product> filterProducts(String category, String containsName, Double minPrice, Double maxPrice);

    public Product findById(String id);

    public void update(String id, Product product);

    public void save(SaveProductDto saveProductDto);

    public void delete(String id);
}
