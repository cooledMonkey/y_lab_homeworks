package controller;

import dto.SaveProductRequest;
import entity.Product;
import service.ProductService;

import java.util.List;

public class ProductController {
    private ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    public void findAll(){
        List<Product> products = productService.findAll();
        for(int i = 0; i < products.size(); i++){
            System.out.println((i + 1) + ". " + products.get(i).toString());
        }
    }

    public void findById(String id){
        System.out.println(productService.findById(id));
    }

    public void createProduct(String name, String category, Double price){
        SaveProductRequest saveProductRequest = new SaveProductRequest(name, category, price);
        productService.save(saveProductRequest);
    }

    public void updateProduct(String id, String name, String category, Double price){
        Product product= new Product(name, category, price);
        productService.update(id, product);
    }

    public void deleteProduct(String id){
        productService.delete(id);
    }

    public void filterProducts(String containsName, String category, String minPrice, String maxPrice){
        List<Product> products = productService.filterProducts(category, containsName, minPrice, maxPrice);
        for(int i = 0; i < products.size(); i++){
            System.out.println((i + 1) + ". " + products.get(i).toString());
        }
    }

    public void getProductsCount(){
        System.out.println(productService.getProductsCount());
    }
}
