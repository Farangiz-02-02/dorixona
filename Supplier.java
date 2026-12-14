public class Supplier {
    String name;
    String phone;

    public Supplier(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }

    @Override
    public String toString() {
        return name + " (" + phone + ")";
    }
}
