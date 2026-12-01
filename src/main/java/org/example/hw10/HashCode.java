package org.example.hw10;

import java.sql.SQLOutput;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class HashCode {
    public static class Product {
        private final String sku;
        private final String name;
        private double price;
        private int quantity;

        Product(String sku, String name, double price, int quantity) {
            this.sku = sku;
            this.name = name;
            this.price = price;
            this.quantity = quantity;
        }

        void setPrice(double price) {
            this.price = price;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Product other = (Product) o;
            return Objects.equals(sku, other.sku);
        }

        @Override
        public int hashCode() {
            return Objects.hash(sku);
        }

        @Override
        public String toString() {
            return sku + " " + name + " " + price;
        }
    }

    static class ProductNoEquals {
        private final String sku;

        ProductNoEquals(String sku) {
            this.sku = sku;
        }
    }

        public static void main(String[] args) {
            Set<Product> products = new HashSet<>();
            Product milk = new Product("SKU-001", "Milk 1l", 25.0, 10);
            Product sameMilk = new Product("SKU-001", "Milk 1 l", 27.5, 3);

            System.out.println("add(milk):    " + products.add(milk));
            System.out.println("add(sameMilk):     " + products.add(sameMilk));
            System.out.println("size:  " + products.size() + ",content: " + products);

            milk.setPrice(19.0);
            System.out.println("contains after setPrice:   " + products.contains(milk));

            Set<ProductNoEquals> broken = new HashSet<>();
            broken.add(new ProductNoEquals("SKU-001"));
            broken.add(new ProductNoEquals("SKU-001"));
            System.out.println("without equals/hashCode size: " + broken.size());
        }
    }



