public class Date implements Comparable<Date> {
    private int day;
    private int month;
    private int year;

    private static final String[] MONTH_NAMES = {
            "January", "February", "March", "April", "May", "June",
            "July", "August", "September", "October", "November", "December"
    };
    private static final String[] DAY_NAMES = {
            "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"
    };

    // Конструктор по умолчанию: 1 января 2000
    public Date() {
        this(1, 1, 2000);
    }

    // Конструктор не бросает исключений: невалидную дату можно создать
    // и проверить через isValidDate()
    public Date(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }

    public int getDay()   { return day; }
    public int getMonth() { return month; }
    public int getYear()  { return year; }

    public static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || year % 400 == 0;
    }

    private static int daysInMonth(int month, int year) {
        switch (month) {
            case 2:
                return isLeapYear(year) ? 29 : 28;  // 29 февраля только в високосный год
            case 4: case 6: case 9: case 11:
                return 30;
            default:
                return 31;
        }
    }

    private static boolean isValid(int d, int m, int y) {
        if (y < 1 || y > 9999) return false;
        if (m < 1 || m > 12) return false;
        return d >= 1 && d <= daysInMonth(m, y);
    }

    public boolean isValidDate() {
        return isValid(day, month, year);
    }

    // Обновляет дату, только если новая дата корректна
    public boolean updateDate(int d, int m, int y) {
        if (!isValid(d, m, y)) {
            System.out.println("Error: cannot update, invalid date " + d + "/" + m + "/" + y);
            return false;
        }
        this.day = d;
        this.month = m;
        this.year = y;
        return true;
    }

    // Количество дней от 01.01.0001 (этот день = 1), григорианский календарь
    private long toDayNumber() {
        long y = year - 1;
        long days = y * 365 + y / 4 - y / 100 + y / 400;
        for (int m = 1; m < month; m++) {
            days += daysInMonth(m, year);
        }
        return days + day;
    }

    private void requireValid() {
        if (!isValidDate()) {
            throw new IllegalStateException("Invalid date: " + day + "/" + month + "/" + year);
        }
    }

    // 01.01.0001 был понедельником
    public String getDayOfWeek() {
        requireValid();
        return DAY_NAMES[(int) ((toDayNumber() - 1) % 7)];
    }

    // Разница в днях (модуль), с учётом високосных лет
    public long calculateDifference(Date other) {
        requireValid();
        other.requireValid();
        return Math.abs(other.toDayNumber() - this.toDayNumber());
    }

    public void printDate() {
        requireValid();
        System.out.println(MONTH_NAMES[month - 1] + " " + day + ", " + year);
    }

    // Сортировка: год -> месяц -> день
    @Override
    public int compareTo(Date o) {
        if (year != o.year) return Integer.compare(year, o.year);
        if (month != o.month) return Integer.compare(month, o.month);
        return Integer.compare(day, o.day);
    }

    @Override
    public String toString() {
        return String.format("%02d/%02d/%04d", day, month, year);
    }
}
