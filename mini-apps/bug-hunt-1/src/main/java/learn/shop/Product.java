package learn.shop;

public class Product {

    private final String name;
    private final String size;

    public Product(String name, String size) {
        this.name = name;
        this.size = size;
    }

    @Override
    public boolean equals(Object other) {
        if (!(other instanceof Product)) {
            return false;
        }
        Product product = (Product) other;
        return name.equals(product.name) && size.equals(product.size);
    }
}
