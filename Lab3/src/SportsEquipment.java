public class SportsEquipment {
    private String name;
    private String brand;
    private double weight;
    private double price;
    private int quantity;

    public SportsEquipment(String name, String brand, double weight, double price, int quantity) {
        this.name = name;
        this.brand = brand;
        this.weight = weight;
        this.price = price;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public String getBrand() {
        return brand;
    }

    public double getWeight() {
        return weight;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SportsEquipment that = (SportsEquipment) obj;
        return Double.compare(that.weight, weight) == 0 &&
                Double.compare(that.price, price) == 0 &&
                quantity == that.quantity &&
                name.equals(that.name) &&
                brand.equals(that.brand);
    }

    @Override
    public int hashCode() {
        int result = name.hashCode();
        result = 31 * result + brand.hashCode();
        long temp = Double.doubleToLongBits(weight);
        result = 31 * result + (int) (temp ^ (temp >>> 32));
        temp = Double.doubleToLongBits(price);
        result = 31 * result + (int) (temp ^ (temp >>> 32));
        result = 31 * result + quantity;
        return result;
    }

    @Override
    public String toString() {
        return String.format("SportsEquipment{name='%s', brand='%s', weight=%.2f, price=%.2f, quantity=%d}",
                name, brand, weight, price, quantity);
    }
}
