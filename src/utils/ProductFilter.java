package utils;

import entity.Product;

public class ProductFilter {
    private String category;
    private Double minPrice;
    private Double maxPrice;
    private String nameContains;

    public ProductFilter() {}

    public static class Builder {
        private ProductFilter filter = new ProductFilter();

        public Builder category(String category) {
            filter.category = category;
            return this;
        }

        public Builder priceRange(double min, double max) {
            filter.minPrice = min;
            filter.maxPrice = max;
            return this;
        }

        public Builder nameContains(String name){
            filter.nameContains = name;
            return this;
        }

        public ProductFilter build() {
            return filter;
        }
    }

    public boolean matches(Product product) {
        if (category != null && !category.equalsIgnoreCase(product.getCategory())) {
            return false;
        }
        if (minPrice != null && product.getPrice() < minPrice) {
            return false;
        }
        if (maxPrice != null && product.getPrice() > maxPrice) {
            return false;
        }
        if (nameContains != null && !product.getName().toLowerCase()
                .contains(nameContains.toLowerCase())) {
            return false;
        }
        return true;
    }
}
