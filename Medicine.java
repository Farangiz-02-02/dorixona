import java.time.LocalDate;

public class Medicine {
    String name;
    double price;
    int quantity;
    LocalDate expiryDate;
    Supplier supplier;

    public Medicine(String name, double price, int quantity, LocalDate expiryDate, Supplier supplier) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.expiryDate = expiryDate;
        this.supplier = supplier;
    }

    public boolean isExpired() {
        return expiryDate.isBefore(LocalDate.now());
    }

    @Override
    public String toString() {
        String holat = isExpired() ? "Muddati o'tgan" : "Yaroqli";
        return name + " | Narxi: " + price + " so'm | Miqdori: " + quantity
                + " dona | Muddati: " + expiryDate + " (" + holat + ") | Yetkazib beruvchi: " + supplier;
    }
}
