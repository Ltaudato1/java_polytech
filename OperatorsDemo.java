public class OperatorsDemo {
    public static void main(String[] args) {
        System.out.println("=== Демонстрация операторов Java ===\n");
        
        // 1. Присваивающие операторы
        System.out.println("1. Присваивающие операторы:");
        int a = 10;
        System.out.println("int a = 10; -> a = " + a);
        
        a += 5; // a = a + 5
        System.out.println("a += 5; -> a = " + a);
        
        a -= 3; // a = a - 3
        System.out.println("a -= 3; -> a = " + a);
        
        a *= 2; // a = a * 2
        System.out.println("a *= 2; -> a = " + a);
        
        a /= 4; // a = a / 4
        System.out.println("a /= 4; -> a = " + a);
        
        a %= 3; // a = a % 3
        System.out.println("a %= 3; -> a = " + a);
        
        // Для String
        String text = "Hello";
        text += " World!";
        System.out.println("String text = \"Hello\"; text += \" World!\"; -> " + text);
        
        // 2. Тернарный оператор
        System.out.println("\n2. Тернарный оператор ? :");
        int x = 5;
        int y = 10;
        String result = (x > y) ? "x больше y" : "x не больше y";
        System.out.println("(x > y) ? \"x больше y\" : \"x не больше y\" = " + result);
        
        // С String
        String name = null;
        String greeting = (name != null) ? "Привет, " + name : "Привет, гость";
        System.out.println("Приветствие: " + greeting);
        
        // 3. Логические операторы
        System.out.println("\n3. Логические операторы:");
        boolean b1 = true;
        boolean b2 = false;
        
        System.out.println("b1 = " + b1 + ", b2 = " + b2);
        System.out.println("b1 || b2 = " + (b1 || b2)); // ИЛИ
        System.out.println("b1 && b2 = " + (b1 && b2)); // И
        System.out.println("b1 | b2 = " + (b1 | b2));   // ИЛИ (поразрядное)
        System.out.println("b1 & b2 = " + (b1 & b2));   // И (поразрядное)
        System.out.println("b1 ^ b2 = " + (b1 ^ b2));   // XOR (исключающее ИЛИ)
        
        // 4. Операторы сравнения
        System.out.println("\n4. Операторы сравнения:");
        System.out.println("x = " + x + ", y = " + y);
        System.out.println("x == y: " + (x == y));
        System.out.println("x != y: " + (x != y));
        System.out.println("x > y: " + (x > y));
        System.out.println("x >= y: " + (x >= y));
        System.out.println("x < y: " + (x < y));
        System.out.println("x <= y: " + (x <= y));
        
        // Для String
        String s1 = "hello";
        String s2 = "HELLO".toLowerCase();
        System.out.println("\nСравнение строк:");
        System.out.println("s1 = \"" + s1 + "\", s2 = \"" + s2 + "\"");
        System.out.println("s1 == s2: " + (s1 == s2)); // Сравнение ссылок
        System.out.println("s1.equals(s2): " + s1.equals(s2)); // Сравнение содержимого
        
        // 5. Побитовые сдвиги
        System.out.println("\n5. Побитовые сдвиги:");
        int num = 16; // 00010000 в двоичной
        System.out.println("num = " + num + " (в двоичной: " + Integer.toBinaryString(num) + ")");
        
        System.out.println("num >> 2 = " + (num >> 2) + " (в двоичной: " + 
                         Integer.toBinaryString(num >> 2) + ")"); // Сдвиг вправо
        System.out.println("num << 2 = " + (num << 2) + " (в двоичной: " + 
                         Integer.toBinaryString(num << 2) + ")"); // Сдвиг влево
        System.out.println("num >>> 2 = " + (num >>> 2) + " (в двоичной: " + 
                         Integer.toBinaryString(num >>> 2) + ")"); // Беззнаковый сдвиг вправо
        
        // 6. Арифметические операторы
        System.out.println("\n6. Арифметические операторы:");
        int m = 15;
        int n = 4;
        System.out.println("m = " + m + ", n = " + n);
        System.out.println("m + n = " + (m + n));
        System.out.println("m - n = " + (m - n));
        System.out.println("m * n = " + (m * n));
        System.out.println("m / n = " + (m / n));
        System.out.println("m % n = " + (m % n));
        
        // Для String
        System.out.println("\nАрифметические операторы для String:");
        System.out.println("\"Hello\" + \" World\" = " + ("Hello" + " World"));
        System.out.println("\"Number: \" + 42 = " + ("Number: " + 42));
        System.out.println("10 + \" apples\" = " + (10 + " apples"));
        
        // 7. Унарные операторы
        System.out.println("\n7. Унарные операторы:");
        int counter = 5;
        System.out.println("Исходное значение counter = " + counter);
        
        // Префиксная форма
        System.out.println("\nПрефиксная форма (++counter, --counter):");
        System.out.println("++counter = " + (++counter)); // Сначала увеличивает, потом возвращает
        System.out.println("Теперь counter = " + counter);
        System.out.println("--counter = " + (--counter)); // Сначала уменьшает, потом возвращает
        System.out.println("Теперь counter = " + counter);
        
        // Постфиксная форма
        System.out.println("\nПостфиксная форма (counter++, counter--):");
        System.out.println("counter++ = " + (counter++)); // Сначала возвращает, потом увеличивает
        System.out.println("Теперь counter = " + counter);
        System.out.println("counter-- = " + (counter--)); // Сначала возвращает, потом уменьшает
        System.out.println("Теперь counter = " + counter);
        
        // Другие унарные операторы
        System.out.println("\nДругие унарные операторы:");
        boolean flag = true;
        System.out.println("!flag = " + (!flag)); // Логическое НЕ
        
        int value = 10;
        System.out.println("-value = " + (-value)); // Унарный минус
        
        // 8. Операторы приведения типов и скобки
        System.out.println("\n8. Операторы приведения типов и скобки:");
        double d = 3.14159;
        int i = (int) d; // Приведение типа
        System.out.println("(int) 3.14159 = " + i);
        
        // Скобки меняют порядок вычислений
        int calc1 = 2 + 3 * 4;   // = 14
        int calc2 = (2 + 3) * 4; // = 20
        System.out.println("2 + 3 * 4 = " + calc1);
        System.out.println("(2 + 3) * 4 = " + calc2);
        
        // Массивы
        int[] arr = new int[5]; // Оператор []
        arr[0] = 1; // Оператор доступа к элементу массива
        System.out.println("arr[0] = " + arr[0]);
    }
}