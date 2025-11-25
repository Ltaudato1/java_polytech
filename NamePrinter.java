/**
 * Программа для вывода имени "Александр" 
 * с использованием Unicode символов в формате \\uXXXX
 * 
 * Кириллица (Cyrillic) в Unicode:
 * А = \\u0410, б = \\u0431, в = \\u0432, г = \\u0433,
 * д = \\u0434, е = \\u0435, л = \\u043B, н = \\u043D,
 * р = \\u0440, с = \\u0441, т = \\u0442, х = \\u0445
 */

public class NamePrinter {
    public static void main(String[] args) {
        String name = "\u0410\u043B\u0435\u043A\u0441\u0430\u043D\u0434\u0440"; // Александр
        System.out.println(name);
    }
}
