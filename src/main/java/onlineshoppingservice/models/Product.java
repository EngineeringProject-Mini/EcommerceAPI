package onlineshoppingservice.models;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import onlineshoppingservice.enums.ProductCategory;

import java.util.UUID;

//@JsonTypeInfo(
//        use = JsonTypeInfo.Id.NAME,
//        include = JsonTypeInfo.As.PROPERTY,
//        property = "type"
//)
//@JsonSubTypes({
//        @JsonSubTypes.Type(value = Product.BaseProduct.class, name = "base")
//})

public  class Product {
    protected String id;

    protected String name;
    protected String description;
    protected double price;
    protected ProductCategory category;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public ProductCategory getCategory() {
        return category;
    }

    public void setCategory(ProductCategory category) {
        this.category = category;
    }

    //    public abstract String getId();
//    public abstract String getName();
//    public abstract String getDescription();
//    public abstract double getPrice();
//    public abstract ProductCategory getCategory();

    // Base implementation for the Builder
//    public static class BaseProduct extends Product {
//        private BaseProduct(String id, String name, String description, double price, ProductCategory category) {
//            this.id = id;
//            this.name = name;
//            this.description = description;
//            this.price = price;
//            this.category = category;
//        }
//        @Override public String getId() { return id; }
//        @Override public String getName() { return name; }
//        @Override public String getDescription() { return description; }
//        @Override public double getPrice() { return price; }
//        @Override public ProductCategory getCategory() { return category; }
//    }
//
//    // Builder Pattern for creating products
//    public static class Builder {
//        private final String name;
//        private final double price;
//        private String description = "";
//        private ProductCategory category;
//
//        public Builder(String name, double price) {
//            this.name = name;
//            this.price = price;
//        }
//        public Builder withDescription(String description) { this.description = description; return this; }
//        public Builder withCategory(ProductCategory category) { this.category = category; return this; }
//        public Product build() {
//            return new BaseProduct(UUID.randomUUID().toString(), name, description, price, category);
//        }
//    }
}
