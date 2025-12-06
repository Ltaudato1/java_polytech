public class StringMethods {
    public static void main(String[] args) {
        String text = "  Hello, Java World!  ";
        String anotherText = "hello, java world!";
        
        // 1. length() — возвращает длину строки
        System.out.println("1. Длина строки: " + text.length());
        
        // 2. trim() — удаляет пробелы в начале и конце строки
        System.out.println("2. trim(): '" + text.trim() + "'");
        
        // 3. toUpperCase() — преобразует строку в верхний регистр
        System.out.println("3. toUpperCase(): " + text.toUpperCase());
        
        // 4. toLowerCase() — преобразует строку в нижний регистр
        System.out.println("4. toLowerCase(): " + text.toLowerCase());
        
        // 5. substring(int begin, int end) — возвращает подстроку
        System.out.println("5. substring(2, 9): " + text.substring(2, 9));
        
        // 6. replace(char old, char new) — заменяет символы в строке
        System.out.println("6. replace('a', 'X'): " + text.replace('a', 'X'));
        
        // 7. equals(Object obj) — сравнивает строки с учётом регистра
        System.out.println("7. equals(): " + text.equals(anotherText));
        
        // 8. equalsIgnoreCase(String str) — сравнивает без учёта регистра
        System.out.println("8. equalsIgnoreCase(): " + text.equalsIgnoreCase(anotherText));
        
        // 9. contains(CharSequence s) — проверяет, содержит ли строка подстроку
        System.out.println("9. contains('Java'): " + text.contains("Java"));
        
        // 10. split(String regex) — разбивает строку по разделителю
        System.out.println("10. split по пробелам:");
        String[] words = text.trim().split(" ");
        for (String word : words) {
            System.out.println("   - " + word);
        }
    }
}