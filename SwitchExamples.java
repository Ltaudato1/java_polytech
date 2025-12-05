public class SwitchExamples {
    public static void main(String[] args) {
        System.out.println("=== Демонстрация всех возможных типов для switch ===\n");
        
        // 1. Целочисленные примитивные типы
        System.out.println("1. Целочисленные примитивные типы:");
        
        // byte
        byte byteValue = 2;
        switch (byteValue) {
            case 1: System.out.println("byte: 1"); break;
            case 2: System.out.println("byte: 2"); break;
            default: System.out.println("byte: другое");
        }
        
        // short
        short shortValue = 10;
        switch (shortValue) {
            case 10: System.out.println("short: 10"); break;
            case 20: System.out.println("short: 20"); break;
            default: System.out.println("short: другое");
        }
        
        // char
        char charValue = 'A';
        switch (charValue) {
            case 'A': System.out.println("char: A"); break;
            case 'B': System.out.println("char: B"); break;
            default: System.out.println("char: другое");
        }
        
        // int
        int intValue = 100;
        switch (intValue) {
            case 100: System.out.println("int: 100"); break;
            case 200: System.out.println("int: 200"); break;
            default: System.out.println("int: другое");
        }
        
        // 2. Целочисленные классы-обертки
        System.out.println("\n2. Целочисленные классы-обертки:");
        
        // Byte (автораспаковка)
        Byte byteObj = 3;
        switch (byteObj) {
            case 1: System.out.println("Byte: 1"); break;
            case 3: System.out.println("Byte: 3"); break;
            default: System.out.println("Byte: другое");
        }
        
        // Short
        Short shortObj = 30;
        switch (shortObj) {
            case 20: System.out.println("Short: 20"); break;
            case 30: System.out.println("Short: 30"); break;
            default: System.out.println("Short: другое");
        }
        
        // Character
        Character charObj = 'C';
        switch (charObj) {
            case 'B': System.out.println("Character: B"); break;
            case 'C': System.out.println("Character: C"); break;
            default: System.out.println("Character: другое");
        }
        
        // Integer
        Integer intObj = 400;
        switch (intObj) {
            case 300: System.out.println("Integer: 300"); break;
            case 400: System.out.println("Integer: 400"); break;
            default: System.out.println("Integer: другое");
        }
        
        // 3. String (начиная с Java 7)
        System.out.println("\n3. String (Java 7+):");
        String stringValue = "hello";
        switch (stringValue) {
            case "hello": 
                System.out.println("String: hello");
                break;
            case "world":
                System.out.println("String: world");
                break;
            default:
                System.out.println("String: другое");
        }
        
        // 4. Enum (перечисления)
        System.out.println("\n4. Enum (перечисления):");
        Day day = Day.WEDNESDAY;
        switch (day) {
            case MONDAY:
                System.out.println("Enum: Понедельник");
                break;
            case WEDNESDAY:
                System.out.println("Enum: Среда");
                break;
            case FRIDAY:
                System.out.println("Enum: Пятница");
                break;
            default:
                System.out.println("Enum: другой день");
        }
        
        // 5. Особые случаи
        System.out.println("\n5. Особые случаи:");
        
        // final переменные
        final int CONST_VALUE = 5;
        switch (CONST_VALUE) {
            case 5: System.out.println("final int: 5"); break;
            default: System.out.println("final int: другое");
        }
        
        // Выражения, которые можно вычислить на этапе компиляции
        switch (2 + 3) {
            case 5: System.out.println("Выражение 2+3 = 5"); break;
            default: System.out.println("Другое");
        }
        
        // 6. НЕДОПУСТИМЫЕ типы
        System.out.println("\n6. Недопустимые типы (закомментировано):");
        
        // long - НЕЛЬЗЯ
        // long longValue = 100L;
        // switch (longValue) { ... } // Ошибка компиляции
        
        // float/double - НЕЛЬЗЯ
        // float floatValue = 1.5f;
        // switch (floatValue) { ... } // Ошибка компиляции
        
        // boolean - НЕЛЬЗЯ
        // boolean boolValue = true;
        // switch (boolValue) { ... } // Ошибка компиляции
        
        // Object (кроме String и Enum) - НЕЛЬЗЯ
        // Object obj = new Object();
        // switch (obj) { ... } // Ошибка компиляции
        
        System.out.println("long, float, double, boolean, Object - недопустимы в switch");
        
        // 7. Switch expressions (Java 14+)
        System.out.println("\n7. Switch expressions (Java 14+):");
        
        String result = switch (day) {
            case MONDAY, FRIDAY -> "Рабочий день";
            case SATURDAY, SUNDAY -> "Выходной";
            default -> {
                String message = "Обычный день";
                yield message; // yield возвращает значение
            }
        };
        System.out.println("Switch expression результат: " + result);
        
        // 8. Pattern Matching (Java 17 preview, Java 21+)
        System.out.println("\n8. Pattern Matching в switch (Java 21+):");
        
        Object obj = "Строка";
        String patternResult = switch (obj) {
            case Integer i -> "Целое число: " + i;
            case String s -> "Строка: " + s;
            case null -> "null объект";
            default -> "Неизвестный тип";
        };
        System.out.println("Pattern matching результат: " + patternResult);
    }
    
    // Enum для демонстрации
    enum Day {
        MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
    }
}
