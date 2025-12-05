public class DecodeDemo {
    public static void main(String[] args) {
        System.out.println("=== Демонстрация метода decode() ===\n");
        
        // Метод decode() есть у классов-оберток: Integer, Long, Short, Byte
        
        // 1. Декодирование десятичных чисел
        System.out.println("1. Декодирование десятичных чисел:");
        Integer dec1 = Integer.decode("123");
        System.out.println("Integer.decode(\"123\") = " + dec1 + " (тип: " + dec1.getClass().getSimpleName() + ")");
        
        Integer dec2 = Integer.decode("+456");
        System.out.println("Integer.decode(\"+456\") = " + dec2);
        
        Integer dec3 = Integer.decode("-789");
        System.out.println("Integer.decode(\"-789\") = " + dec3);
        
        // 2. Декодирование шестнадцатеричных чисел (с префиксом 0x или #)
        System.out.println("\n2. Декодирование шестнадцатеричных чисел:");
        Integer hex1 = Integer.decode("0xFF");     // 0x префикс
        System.out.println("Integer.decode(\"0xFF\") = " + hex1 + " (десятичное: " + hex1 + ")");
        
        Integer hex2 = Integer.decode("#FF00");    // # префикс
        System.out.println("Integer.decode(\"#FF00\") = " + hex2 + " (десятичное: " + hex2 + ")");
        
        Integer hex3 = Integer.decode("0x1A3F");
        System.out.println("Integer.decode(\"0x1A3F\") = " + hex3 + " (десятичное: " + hex3 + ")");
        
        // 3. Декодирование восьмеричных чисел (с префиксом 0)
        System.out.println("\n3. Декодирование восьмеричных чисел:");
        Integer oct1 = Integer.decode("0123");      // 0 префикс
        System.out.println("Integer.decode(\"0123\") = " + oct1 + " (восьмеричное 0123 = десятичное " + oct1 + ")");
        
        Integer oct2 = Integer.decode("0777");
        System.out.println("Integer.decode(\"0777\") = " + oct2 + " (восьмеричное 0777 = десятичное " + oct2 + ")");
        
        // 4. Декодирование для других числовых типов
        System.out.println("\n4. Декодирование для других типов:");
        Long longVal = Long.decode("0xFFFFFFFFL");
        System.out.println("Long.decode(\"0xFFFFFFFFL\") = " + longVal + " (тип: " + longVal.getClass().getSimpleName() + ")");
        
        Short shortVal = Short.decode("0x7FFF");
        System.out.println("Short.decode(\"0x7FFF\") = " + shortVal + " (тип: " + shortVal.getClass().getSimpleName() + ")");
        
        Byte byteVal = Byte.decode("0x7F");
        System.out.println("Byte.decode(\"0x7F\") = " + byteVal + " (тип: " + byteVal.getClass().getSimpleName() + ")");
        
        // 5. BigInteger тоже имеет метод decode()
        System.out.println("\n5. Декодирование BigInteger:");
        java.math.BigInteger bigInt1 = new java.math.BigInteger("12345678901234567890");
        java.math.BigInteger bigInt2 = new java.math.BigInteger("0xFFFFFFFFFFFFFFFF");
        System.out.println("BigInteger десятичное: " + bigInt1);
        System.out.println("BigInteger шестнадцатеричное: " + bigInt2);
        
        // 6. Обработка исключений при некорректном формате
        System.out.println("\n6. Обработка исключений:");
        try {
            Integer invalid1 = Integer.decode("ABC");
            System.out.println("Integer.decode(\"ABC\") = " + invalid1);
        } catch (NumberFormatException e) {
            System.out.println("Ошибка при декодировании \"ABC\": " + e.getMessage());
        }
        
        try {
            Integer invalid2 = Integer.decode("0xGG");
            System.out.println("Integer.decode(\"0xGG\") = " + invalid2);
        } catch (NumberFormatException e) {
            System.out.println("Ошибка при декодировании \"0xGG\": " + e.getMessage());
        }
        
        try {
            Integer invalid3 = Integer.decode("1.23");
            System.out.println("Integer.decode(\"1.23\") = " + invalid3);
        } catch (NumberFormatException e) {
            System.out.println("Ошибка при декодировании \"1.23\": " + e.getMessage());
        }
        
        // 7. Сравнение с другими методами парсинга
        System.out.println("\n7. Сравнение decode() с другими методами:");
        
        String numberStr = "0xFF";
        
        // Использование decode()
        Integer fromDecode = Integer.decode(numberStr);
        System.out.println("Integer.decode(\"0xFF\") = " + fromDecode);
        
        // Эквивалент с использованием parseInt() с указанием системы счисления
        Integer fromParseInt = Integer.parseInt(numberStr.substring(2), 16);
        System.out.println("Integer.parseInt(\"FF\", 16) = " + fromParseInt);
        
        // Преимущество decode() - автоматическое определение системы счисления
        String[] testNumbers = {"123", "0xFF", "0123", "-456", "+789"};
        System.out.println("\nАвтоматическое определение системы счисления:");
        for (String num : testNumbers) {
            Integer result = Integer.decode(num);
            System.out.println("decode(\"" + num + "\") -> " + result);
        }
        
        // 8. Практическое применение
        System.out.println("\n8. Практическое применение:");
        
        // Чтение настроек из файла конфигурации
        String colorHex = "#FF5733";
        Integer colorValue = Integer.decode(colorHex);
        System.out.println("Цвет \"" + colorHex + "\" в десятичном виде: " + colorValue);
        
        // Чтение прав доступа (восьмеричные)
        String filePermissions = "0644";
        Integer permissions = Integer.decode(filePermissions);
        System.out.println("Права доступа \"" + filePermissions + "\" в десятичном виде: " + permissions);
        
        // Чтение флагов (шестнадцатеричные)
        String flags = "0x1F";
        Integer flagValue = Integer.decode(flags);
        System.out.println("Флаги \"" + flags + "\" в десятичном виде: " + flagValue);
        
        // 9. Особенности для отрицательных чисел в разных системах счисления
        System.out.println("\n9. Отрицательные числа в разных системах счисления:");
        
        Integer negDec = Integer.decode("-100");
        System.out.println("Десятичное: -100 -> " + negDec);
        
        Integer negHex = Integer.decode("-0x64");
        System.out.println("Шестнадцатеричное: -0x64 -> " + negHex + " (эквивалентно -100)");
        
        Integer negOct = Integer.decode("-0144");
        System.out.println("Восьмеричное: -0144 -> " + negOct + " (эквивалентно -100)");
        
        // 10. Декодирование с пробелами (вызовет исключение)
        System.out.println("\n10. Проверка на пробелы:");
        try {
            Integer withSpaces = Integer.decode(" 123 ");
            System.out.println("Integer.decode(\" 123 \") = " + withSpaces);
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: пробелы не допускаются в методе decode()");
        }
    }
}