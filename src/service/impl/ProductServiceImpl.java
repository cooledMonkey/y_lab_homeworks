package service.impl;

import dto.SaveProductRequest;
import entity.ActionType;
import entity.AuditRecord;
import entity.Product;
import exception.ProductNotFoundException;
import repository.ProductRepository;
import service.AuditService;
import service.AuthService;
import service.ProductService;
import utils.ProductFilter;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository = new ProductRepository();
    private AuditService auditService;
    private AuthService authService;

    public ProductServiceImpl(AuditService auditService, AuthService authService) {
        this.auditService = auditService;
        this.authService = authService;
    }

    @Override
    public List<Product> findAll(){
        auditService.save(new AuditRecord(authService.getCurrentUser().get(), ActionType.PRODUCT_FIND_ALL));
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
        auditService.save(new AuditRecord(authService.getCurrentUser().get(), ActionType.FILTER_PRODUCTS));
        return productRepository.filterProducts(productFilter);
    }

    @Override
    public Product findById(String id){
        Optional<Product> optionalProduct = productRepository.findById(id);
        if(optionalProduct.isEmpty()){
            System.out.println("Продукта с таким id не найдено");
        }
        auditService.save(new AuditRecord(authService.getCurrentUser().get(), ActionType.PRODUCT_FIND_BY_ID));
        return optionalProduct.get();
    }

    @Override
    public void update(String id, Product product){
        if(productRepository.findById(id).isEmpty()){
            System.out.println("Продукта с таким id не найдено");
        }
        else{
            productRepository.update(id, product);
            auditService.save(new AuditRecord(authService.getCurrentUser().get(), ActionType.PRODUCT_UPDATE));
        }

    }

    @Override
    public void save(SaveProductRequest saveProductDto){
        Product product = new Product(null, saveProductDto.getName(), saveProductDto.getCategory(),
                saveProductDto.getPrice());
        productRepository.save(product);
        auditService.save(new AuditRecord(authService.getCurrentUser().get(), ActionType.PRODUCT_ADD));
    }

    @Override
    public void delete(String id){
        productRepository.deleteById(id);
        auditService.save(new AuditRecord(authService.getCurrentUser().get(), ActionType.PRODUCT_DELETE));
    }
}
