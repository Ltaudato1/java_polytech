import java.util.Formatter;
import java.util.Calendar;
import java.util.Locale;

public class FormatterExample {
    public static void main(String[] args) {
        // Создаем объект Formatter для вывода в консоль
        Formatter formatter = new Formatter();
        
        // 1. %s - строковое представление
        String name = "Анна";
        formatter.format("1. Имя: %s%n", name);
        
        // 2. %d - десятичное целое число
        int age = 25;
        int height = 180;
        formatter.format("2. Возраст: %d лет, рост: %d см%n", age, height);
        
        // 3. %f - число с плавающей точкой
        double price = 1234.5678;
        double temperature = 23.456;
        // Можно указать точность: %.2f - 2 знака после запятой
        formatter.format("3. Цена: %.2f руб., температура: %.1f°C%n", price, temperature);
        
        // 4. %b - логическое значение
        boolean isStudent = true;
        boolean hasDiscount = false;
        formatter.format("4. Студент: %b, скидка: %b%n", isStudent, hasDiscount);
        
        // 5. %t - время и дата
        Calendar calendar = Calendar.getInstance();
        // %tH - час (00-23), %tM - минуты, %tS - секунды
        // %td - день месяца, %tm - месяц, %tY - год
        formatter.format("5. Текущее время: %tH:%tM:%tS%n", calendar, calendar, calendar);
        formatter.format("   Дата: %td.%tm.%tY%n", calendar, calendar, calendar);
        
        System.out.println(formatter);
        
        formatter.close();
    }
}