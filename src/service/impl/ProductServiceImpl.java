package service.impl;

import dto.SaveProductRequest;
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
        return productRepository.findAll().values().stream().toList();
    }

    @Override
    public List<Product> filterProducts(String category, String containsName, String minPriceStr, String maxPriceStr){
        Double minPrice = Double.parseDouble(minPriceStr);
        Double maxPrice = Double.parseDouble(maxPriceStr);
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
            System.out.println("Продукта с таким id не найдено");
        }
        return optionalProduct.get();
    }

    @Override
    public void update(String id, Product product){
        if(productRepository.findById(id).isEmpty()){
            System.out.println("Продукта с таким id не найдено");
        }
        else{
            productRepository.update(id, product);
        }

    }

    @Override
    public void save(SaveProductRequest saveProductDto){
        Product product = new Product(null, saveProductDto.getName(), saveProductDto.getCategory(),
                saveProductDto.getPrice());
        productRepository.save(product);
    }

    @Override
    public void delete(String id){
        productRepository.deleteById(id);
    }
}
