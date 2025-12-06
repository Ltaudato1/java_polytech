import java.util.Calendar;
import java.util.Formatter;
import java.util.Locale;

public class DateTimeFormatting {
    public static void main(String[] args) {
        // Создаем объект Calendar с текущей датой и временем
        Calendar calendar = Calendar.getInstance();
        
        // Устанавливаем конкретную дату и время для наглядности
        calendar.set(2024, Calendar.MARCH, 15, 14, 30, 45);
        calendar.set(Calendar.MILLISECOND, 123);
        
        // Создаем Formatter для вывода
        Formatter formatter = new Formatter();
        
        // 1. %tH - Час в 24-часовом формате (00-23)
        formatter.format("1. Текущий час (24ч формат): %tH%n", calendar);
        
        // 2. %tI - Час в 12-часовом формате (1-12)
        formatter.format("2. Текущий час (12ч формат): %tI%n", calendar);
        
        // 3. %tM - Минуты (00-59)
        formatter.format("3. Минуты: %tM%n", calendar);
        
        // 4. %tS - Секунды (00-59)
        formatter.format("4. Секунды: %tS%n", calendar);
        
        // 5. %tL - Миллисекунды (000-999)
        formatter.format("5. Миллисекунды: %tL%n", calendar);
        
        System.out.println(formatter);
        formatter.close();
    }
}