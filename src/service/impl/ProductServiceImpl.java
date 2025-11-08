package service.impl;

import dto.SaveProductDto;
import entity.Product;
import exception.ProductNotFoundException;
import repository.ProductRepository;
import service.ProductService;
import utils.ProductFilter;

import java.util.List;
import java.util.Optional;

public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository = new ProductRepository();

    @Override
    public List<Product> findAll(){
        return (List<Product>) productRepository.findAll().values();
    }

    @Override
    public List<Product> filterProducts(String category, String containsName, Double minPrice, Double maxPrice){
        ProductFilter productFilter = new ProductFilter.Builder()
                .category(category)
                .priceRange(minPrice, maxPrice)
                .nameContains(containsName)
                .build();
        return productRepository.filterProducts(productFilter);
    }

    @Override
    public Product findById(String id){
        Optional<Product> optionalProduct = productRepository.findById(id);
        if(optionalProduct.isEmpty()){
            throw new ProductNotFoundException();
        }
        return optionalProduct.get();
    }

    @Override
    public void update(String id, Product product){
        if(productRepository.findById(id).isEmpty()){
            throw new ProductNotFoundException();
        }
        productRepository.update(id, product);
    }

    @Override
    public void save(SaveProductDto saveProductDto){
        Product product = new Product(null, saveProductDto.getName(), saveProductDto.getCategory(),
                saveProductDto.getPrice());
        productRepository.save(product);
    }

    @Override
    public void delete(String id){
        productRepository.deleteById(id);
    }
}
