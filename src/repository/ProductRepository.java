package repository;

import entity.Product;
import utils.ProductFilter;

import java.util.*;

public class ProductRepository {
    private Map<String, Product> products = new HashMap<>();

    public ProductRepository() {
        initializeData();
    }

    private void initializeData() {
        products.put("1", new Product("1", "Керлер", "Красота", 999.99));
        products.put("2", new Product("2", "Расческа", "Красота", 899.99));
        products.put("3", new Product("3", "Гантели 1 кг", "Спорт", 1199.99));
        products.put("4", new Product("4", "Велотренажер", "Спорт", 1299.99));
        products.put("5", new Product("5", "USB Type C", "Техника", 249.99));
    }

    public Map<String, Product> findAll(){
        return products;
    }

    public Optional<Product> findById(String id){
        return Optional.ofNullable(products.get(id));
    }

    public void save(Product product){
        product.setId(UUID.randomUUID().toString());
        products.put(product.getId(), product);
    }

    public void deleteById(String id){
        products.remove(id);
    }

    public void update(String id, Product product){
        product.setId(id);
        products.put(id, product);
    }

    public List<Product> filterProducts(ProductFilter productFilter){
        return products.values().stream().filter(productFilter::matches).toList();
    }

    public int getProductCount(){
        return products.size();
    }
}