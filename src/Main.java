import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // 1. Валидные и невалидные даты
        Date d1 = new Date(15, 8, 2023);
        Date d2 = new Date(29, 2, 2024);   // високосный год - валидна
        Date d3 = new Date(29, 2, 2023);   // не високосный - невалидна
        Date d4 = new Date(31, 4, 2023);   // в апреле 30 дней - невалидна
        Date d5 = new Date(1, 13, 2023);   // нет 13-го месяца - невалидна

        System.out.println("=== Validation ===");
        Date[] all = {d1, d2, d3, d4, d5};
        for (Date d : all) {
            System.out.println(d + " -> " + (d.isValidDate() ? "valid" : "INVALID"));
        }

        // 2. Обновление даты
        System.out.println("\n=== Update ===");
        d1.updateDate(1, 1, 2023);
        System.out.println("After valid update: " + d1);
        d1.updateDate(30, 2, 2023);        // неудачное обновление
        System.out.println("After invalid update: " + d1);

        // 3. День недели и красивый вывод
        System.out.println("\n=== Day of week ===");
        d1.printDate();
        System.out.println(d1.getDayOfWeek());   // Sunday

        try {
            System.out.println(d3.getDayOfWeek());
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // 4. Разница между датами
        System.out.println("\n=== Difference ===");
        Date a = new Date(1, 1, 2023);
        Date b = new Date(1, 1, 2024);
        System.out.println(a + " to " + b + ": " + a.calculateDifference(b) + " days");  // 365
        Date c = new Date(1, 1, 2025);
        System.out.println(b + " to " + c + ": " + b.calculateDifference(c) + " days");  // 366 (2024 високосный)

        try {
            a.calculateDifference(d4);
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // 5. Сортировка
        System.out.println("\n=== Sorting ===");
        List<Date> list = new ArrayList<>();
        list.add(new Date(15, 3, 2022));
        list.add(new Date(1, 1, 2023));
        list.add(new Date(20, 12, 2021));
        list.add(new Date(10, 3, 2022));
        list.add(new Date(5, 7, 2023));

        System.out.println("Before: " + list);
        Collections.sort(list);
        System.out.println("After:  " + list);
    }
}
