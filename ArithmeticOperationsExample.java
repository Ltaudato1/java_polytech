/**
 * Примеры арифметических операций с переменными различных типов
 * 
 * Правило преобразования типов (Type Promotion):
 * Когда операция выполняется над переменными разных типов,
 * оба операнда преобразуются к большему типу.
 * 
 * Иерархия типов: byte < short < int < long < float < double
 * 
 * Дополнительное правило:
 * - Если хотя бы один операнд типа byte или short, результат будет int
 * - При операции с разными типами результат - больший из двух типов
 */

public class ArithmeticOperationsExample {
    
    static void demo_byte_short() {
        System.out.println("=== ОПЕРАЦИИ С BYTE И SHORT (результат INT) ===\n");
        
        byte b = 10;
        short s = 20;
        
        // byte + short = int
        int result1 = b + s;
        System.out.println("byte (10) + short (20):");
        System.out.println("  Типы: byte + short");
        System.out.println("  Преобразование: byte → int, short → int");
        System.out.println("  Результат: " + result1 + " (тип: int)");
        System.out.println();
        
        // byte * short = int
        int result2 = b * s;
        System.out.println("byte (10) * short (20):");
        System.out.println("  Типы: byte * short");
        System.out.println("  Преобразование: byte → int, short → int");
        System.out.println("  Результат: " + result2 + " (тип: int)");
        System.out.println();
    }
    
    static void demo_byte_short_int() {
        System.out.println("=== ОПЕРАЦИИ С BYTE/SHORT И INT (результат INT) ===\n");
        
        byte b = 5;
        short s = 10;
        int i = 100;
        
        // byte + int = int
        int result1 = b + i;
        System.out.println("byte (5) + int (100):");
        System.out.println("  Типы: byte + int");
        System.out.println("  Преобразование: byte → int, int → int");
        System.out.println("  Результат: " + result1 + " (тип: int)");
        System.out.println();
        
        // short - int = int
        int result2 = s - i;
        System.out.println("short (10) - int (100):");
        System.out.println("  Типы: short - int");
        System.out.println("  Преобразование: short → int, int → int");
        System.out.println("  Результат: " + result2 + " (тип: int)");
        System.out.println();
        
        // byte * int = int
        int result3 = b * i;
        System.out.println("byte (5) * int (100):");
        System.out.println("  Типы: byte * int");
        System.out.println("  Результат: " + result3 + " (тип: int)");
        System.out.println();
    }
    
    static void demo_int_long() {
        System.out.println("=== ОПЕРАЦИИ С INT И LONG (результат LONG) ===\n");
        
        int i = 1_000_000;
        long l = 5_000_000_000L;
        
        // int + long = long
        long result1 = i + l;
        System.out.println("int (1,000,000) + long (5,000,000,000):");
        System.out.println("  Типы: int + long");
        System.out.println("  Преобразование: int → long, long → long");
        System.out.println("  Результат: " + result1 + " (тип: long)");
        System.out.println();
        
        // int * long = long
        long result2 = i * l;
        System.out.println("int (1,000,000) * long (5,000,000,000):");
        System.out.println("  Типы: int * long");
        System.out.println("  Преобразование: int → long");
        System.out.println("  Результат: " + result2 + " (тип: long)");
        System.out.println("  Примечание: Если бы результат был int, было бы переполнение!");
        System.out.println();
    }
    
    static void demo_long_float() {
        System.out.println("=== ОПЕРАЦИИ С LONG И FLOAT (результат FLOAT) ===\n");
        
        long l = 1_000_000_000L;
        float f = 3.14f;
        
        // long + float = float
        float result1 = l + f;
        System.out.println("long (1,000,000,000) + float (3.14):");
        System.out.println("  Типы: long + float");
        System.out.println("  Преобразование: long → float, float → float");
        System.out.println("  Результат: " + result1 + " (тип: float)");
        System.out.println("  Примечание: Long преобразуется в float, может быть потеря точности");
        System.out.println();
        
        // long / float = float
        float result2 = l / f;
        System.out.println("long (1,000,000,000) / float (3.14):");
        System.out.println("  Типы: long / float");
        System.out.println("  Результат: " + result2 + " (тип: float)");
        System.out.println();
    }
    
    static void demo_float_double() {
        System.out.println("=== ОПЕРАЦИИ С FLOAT И DOUBLE (результат DOUBLE) ===\n");
        
        float f = 3.14f;
        double d = 2.71828;
        
        // float + double = double
        double result1 = f + d;
        System.out.println("float (3.14f) + double (2.71828):");
        System.out.println("  Типы: float + double");
        System.out.println("  Преобразование: float → double, double → double");
        System.out.println("  Результат: " + result1 + " (тип: double)");
        System.out.println();
        
        // float * double = double
        double result2 = f * d;
        System.out.println("float (3.14f) * double (2.71828):");
        System.out.println("  Типы: float * double");
        System.out.println("  Результат: " + result2 + " (тип: double)");
        System.out.println();
    }
    
    static void demo_complex_mixed() {
        System.out.println("=== СЛОЖНЫЕ СМЕШАННЫЕ ОПЕРАЦИИ ===\n");
        
        byte b = 5;
        short s = 10;
        int i = 100;
        long l = 1000L;
        float f = 3.5f;
        double d = 2.5;
        
        // byte + short + int = int
        int result1 = b + s + i;
        System.out.println("byte (5) + short (10) + int (100):");
        System.out.println("  Вычисление слева направо: (5 + 10) + 100 = 15 + 100");
        System.out.println("  Шаг 1: byte + short = int (15)");
        System.out.println("  Шаг 2: int + int = int (115)");
        System.out.println("  Результат: " + result1 + " (тип: int)");
        System.out.println();
        
        // byte + short + int + long = long
        long result2 = b + s + i + l;
        System.out.println("byte (5) + short (10) + int (100) + long (1000):");
        System.out.println("  Результат: " + result2 + " (тип: long)");
        System.out.println();
        
        // byte + short + int + long + float = float
        float result3 = b + s + i + l + f;
        System.out.println("byte (5) + short (10) + int (100) + long (1000) + float (3.5):");
        System.out.println("  Результат: " + result3 + " (тип: float)");
        System.out.println();
        
        // Со всеми типами, включая double
        double result4 = b + s + i + l + f + d;
        System.out.println("byte (5) + short (10) + int (100) + long (1000) + float (3.5) + double (2.5):");
        System.out.println("  Результат: " + result4 + " (тип: double)");
        System.out.println();
    }
    
    public static void main(String[] args) {
        demo_byte_short();
        System.out.println("=".repeat(80) + "\n");
        
        demo_byte_short_int();
        System.out.println("=".repeat(80) + "\n");
        
        demo_int_long();
        System.out.println("=".repeat(80) + "\n");
        
        demo_long_float();
        System.out.println("=".repeat(80) + "\n");
        
        demo_float_double();
        System.out.println("=".repeat(80) + "\n");
        
        demo_complex_mixed();
        System.out.println("=".repeat(80) + "\n");
    }
}
