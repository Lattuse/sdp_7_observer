package realestate.model;

public class Property {
    private String address;
    private float price;
    private float area;

    public Property(String address, float price, float area) {
        this.address = address;
        this.price = price;
        this.area = area;
    }

    public String getAddress() {
        return address;
    }

    public double getPrice() {
        return price;
    }

    public double getArea() {
        return area;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public void setArea(float area) {
        this.area = area;
    }

    @Override
    public String toString() {
        return "Property{" +
                "address='" + address + '\'' +
                ", price=" + price +
                ", area=" + area + " m²" +
                '}';
    }
}

