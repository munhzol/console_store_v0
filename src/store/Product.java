package store;

public class Product {
    private String name;
    private String department;
    private double price;

    public Product(String name, String department, double price) {
        this.name = name;
        this.department = department;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Product{" +
                "name='" + name + '\'' +
                ", price=" + price +
                ", department='" + department + '\'' +
                '}';
    }
}
