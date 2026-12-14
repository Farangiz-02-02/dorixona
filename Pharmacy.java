import java.util.ArrayList;

public class Pharmacy {
    ArrayList<Medicine> medicines = new ArrayList<>();

    public void addMedicine(Medicine m) {
        medicines.add(m);
        System.out.println("Qo'shildi: " + m.name);
    }

    public void showAll() {
        if (medicines.isEmpty()) {
            System.out.println("Dorilar ro'yxati bo'sh.");
            return;
        }
        for (Medicine m : medicines) {
            System.out.println(m);
        }
    }

    private Medicine findMedicine(String name) {
        for (Medicine m : medicines) {
            if (m.name.equalsIgnoreCase(name)) {
                return m;
            }
        }
        return null;
    }

    public void updatePrice(String name, double newPrice) {
        Medicine m = findMedicine(name);
        if (m != null) {
            m.price = newPrice;
            System.out.println(m.name + " narxi yangilandi: " + newPrice);
        } else {
            System.out.println("Dori topilmadi.");
        }
    }

    public void updateQuantity(String name, int newQuantity) {
        Medicine m = findMedicine(name);
        if (m != null) {
            m.quantity = newQuantity;
            System.out.println(m.name + " miqdori yangilandi: " + newQuantity);
        } else {
            System.out.println("Dori topilmadi.");
        }
    }

    public void checkExpiry() {
        for (Medicine m : medicines) {
            String status = m.isExpired() ? "[MUDDATI O'TGAN] " : "[YAROQLI] ";
            System.out.println(status + m);
        }
    }

    public void searchByName(String keyword) {
        boolean found = false;
        for (Medicine m : medicines) {
            if (m.name.toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(m);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Bunday dori topilmadi.");
        }
    }
}
