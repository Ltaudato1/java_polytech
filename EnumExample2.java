// Перечисление с дополнительным методом
enum Day {
    MONDAY("Понедельник", true),
    TUESDAY("Вторник", true),
    WEDNESDAY("Среда", true),
    THURSDAY("Четверг", true),
    FRIDAY("Пятница", true),
    SATURDAY("Суббота", false),
    SUNDAY("Воскресенье", false);
    
    private final String russianName;
    private final boolean isWorkDay;
    
    // Конструктор
    Day(String russianName, boolean isWorkDay) {
        this.russianName = russianName;
        this.isWorkDay = isWorkDay;
    }
    
    // Дополнительный метод
    public Day nextDay() {
        // Возвращает следующий день недели
        int nextOrdinal = (this.ordinal() + 1) % values().length;
        return values()[nextOrdinal];
    }
    
    // Еще один метод
    public boolean isWeekend() {
        return !isWorkDay;
    }

    public String getRussianName() {
        return russianName;
    }
}

// Демонстрация использования
class EnumExample2 {
    public static void main(String[] args) {
        Day today = Day.MONDAY;
        System.out.println("Сегодня: " + today.getRussianName());
        System.out.println("Завтра: " + today.nextDay().getRussianName());
        System.out.println("Выходной? " + today.isWeekend());
    }
}