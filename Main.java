¬¬import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Pharmacy pharmacy = new Pharmacy();

        Supplier s1 = new Supplier("UzPharm", "+998901234567");
        Supplier s2 = new Supplier("NobelPharm", "+998917654321");

        pharmacy.addMedicine(new Medicine("Paratsetamol", 5000, 40, LocalDate.of(2027, 8, 15), s1));
        pharmacy.addMedicine(new Medicine("Amoksitsillin", 24000, 15, LocalDate.of(2025, 3, 10), s2));
        pharmacy.addMedicine(new Medicine("Sitramon", 4000, 60, LocalDate.of(2027, 11, 20), s1));

        while (true) {
            System.out.println("\n1. Dorilarni ko'rish");
            System.out.println("2. Dori qo'shish");
            System.out.println("3. Narxni o'zgartirish");
            System.out.println("4. Miqdorni o'zgartirish");
            System.out.println("5. Yaroqlilik muddatini tekshirish");
            System.out.println("6. Nomi bo'yicha qidirish");
            System.out.println("0. Chiqish");
            System.out.print("Tanlang: ");

            int choice = Integer.parseInt(sc.nextLine());

            if (choice == 1) {
                pharmacy.showAll();
            } else if (choice == 2) {
                System.out.print("Dori nomi: ");
                String name = sc.nextLine();
                System.out.print("Narxi: ");
                double price = Double.parseDouble(sc.nextLine());
                System.out.print("Miqdori: ");
                int qty = Integer.parseInt(sc.nextLine());
                System.out.print("Muddati (YYYY-MM-DD): ");
                LocalDate date = LocalDate.parse(sc.nextLine());
                System.out.print("Yetkazib beruvchi nomi: ");
                String sName = sc.nextLine();
                System.out.print("Yetkazib beruvchi telefoni: ");
                String sPhone = sc.nextLine();

                pharmacy.addMedicine(new Medicine(name, price, qty, date, new Supplier(sName, sPhone)));
            } else if (choice == 3) {
                System.out.print("Dori nomi: ");
                String name = sc.nextLine();
                System.out.print("Yangi narx: ");
                double price = Double.parseDouble(sc.nextLine());
                pharmacy.updatePrice(name, price);
            } else if (choice == 4) {
                System.out.print("Dori nomi: ");
                String name = sc.nextLine();
                System.out.print("Yangi miqdor: ");
                int qty = Integer.parseInt(sc.nextLine());
                pharmacy.updateQuantity(name, qty);
            } else if (choice == 5) {
                pharmacy.checkExpiry();
            } else if (choice == 6) {
                System.out.print("Qidirish uchun nom: ");
                String word = sc.nextLine();
                pharmacy.searchByName(word);
            } else if (choice == 0) {
                System.out.println("Dastur tugadi.");
                break;
            } else {
                System.out.println("Noto'g'ri tanlov!");
            }
        }
    }
}
