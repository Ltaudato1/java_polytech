/**
 * Примеры сужающего преобразования типов (Narrowing Type Conversion)
 * 
 * Сужающее преобразование - это явное преобразование от большего типа к меньшему.
 * Иерархия типов: byte < short < int < long < float < double
 */

public class NarrowingConversionExample {
    static void demo_double_to_float() {
        System.out.println("=== СУЖЕНИЕ: double → float ===\n");
        
        double d1 = 3.14159265359;
        float f1 = (float) d1;
        
        System.out.println("Исходное значение (double): " + d1);
        System.out.println("После преобразования (float): " + f1);
        System.out.println();
        
        // Большое число в double
        double d2 = 123_456_789.987654321;
        float f2 = (float) d2;
        
        System.out.println("Исходное значение (double): " + d2);
        System.out.println("После преобразования (float): " + f2);
        System.out.println("Разница: " + Math.abs(d2 - f2));
        System.out.println();
    }
    
    static void demo_float_to_long() {
        System.out.println("=== СУЖЕНИЕ: float → long ===\n");
        
        float f1 = 123.456f;
        long l1 = (long) f1;
        
        System.out.println("Исходное значение (float): " + f1);
        System.out.println("После преобразования (long): " + l1);
        System.out.println("Дробная часть отсекается!");
        System.out.println();
        
        float f2 = -987.654f;
        long l2 = (long) f2;
        
        System.out.println("Исходное значение (float): " + f2);
        System.out.println("После преобразования (long): " + l2);
        System.out.println();
    }
    
    static void demo_long_to_int() {
        System.out.println("=== СУЖЕНИЕ: long → int ===\n");
        
        // Нормальное преобразование (число вмещается в int)
        long l1 = 12_345L;
        int i1 = (int) l1;
        
        System.out.println("Исходное значение (long): " + l1);
        System.out.println("После преобразования (int): " + i1);
        System.out.println("Результат верен, число вмещается в int");
        System.out.println();
        
        // ПЕРЕПОЛНЕНИЕ - число не вмещается в int
        long l2 = 5_000_000_000L;
        int i2 = (int) l2;
        
        System.out.println("Исходное значение (long): " + l2);
        System.out.println("После преобразования (int): " + i2);
        System.out.println("ПЕРЕПОЛНЕНИЕ! Integer.MAX_VALUE = " + Integer.MAX_VALUE);
        System.out.println("Integer.MIN_VALUE = " + Integer.MIN_VALUE);
        System.out.println();
        
        // Отрицательное число, которое вмещается
        long l3 = -1_000_000_000L;
        int i3 = (int) l3;
        
        System.out.println("Исходное значение (long): " + l3);
        System.out.println("После преобразования (int): " + i3);
        System.out.println();
    }
    
    static void demo_long_to_short() {
        System.out.println("=== СУЖЕНИЕ: long → short ===\n");
        
        // Нормальное преобразование
        long l1 = 100L;
        short s1 = (short) l1;
        
        System.out.println("Исходное значение (long): " + l1);
        System.out.println("После преобразования (short): " + s1);
        System.out.println("Диапазон short: " + Short.MIN_VALUE + " до " + Short.MAX_VALUE);
        System.out.println();
        
        // ПЕРЕПОЛНЕНИЕ
        long l2 = 100_000L;
        short s2 = (short) l2;
        
        System.out.println("Исходное значение (long): " + l2);
        System.out.println("После преобразования (short): " + s2);
        System.out.println("ПЕРЕПОЛНЕНИЕ! Short.MAX_VALUE = " + Short.MAX_VALUE);
        System.out.println();
    }
    
    static void demo_long_to_byte() {
        System.out.println("=== СУЖЕНИЕ: long → byte ===\n");
        
        // Нормальное преобразование
        long l1 = 50L;
        byte b1 = (byte) l1;
        
        System.out.println("Исходное значение (long): " + l1);
        System.out.println("После преобразования (byte): " + b1);
        System.out.println("Диапазон byte: " + Byte.MIN_VALUE + " до " + Byte.MAX_VALUE);
        System.out.println();
        
        // ПЕРЕПОЛНЕНИЕ
        long l2 = 300L;
        byte b2 = (byte) l2;
        
        System.out.println("Исходное значение (long): " + l2);
        System.out.println("После преобразования (byte): " + b2);
        System.out.println("ПЕРЕПОЛНЕНИЕ! Byte.MAX_VALUE = " + Byte.MAX_VALUE);
        System.out.println();
        
        // Отрицательное число за пределами диапазона
        long l3 = -500L;
        byte b3 = (byte) l3;
        
        System.out.println("Исходное значение (long): " + l3);
        System.out.println("После преобразования (byte): " + b3);
        System.out.println();
    }
    
    static void demo_int_to_byte_short() {
        System.out.println("=== СУЖЕНИЕ: int → byte и int → short ===\n");
        
        // int -> byte (нормально)
        int i1 = 100;
        byte b1 = (byte) i1;
        System.out.println("int (100) → byte: " + b1);
        
        // int -> byte (переполнение)
        int i2 = 500;
        byte b2 = (byte) i2;
        System.out.println("int (500) → byte: " + b2 + " (ПЕРЕПОЛНЕНИЕ)");
        System.out.println();
        
        // int -> short (нормально)
        int i3 = 1000;
        short s3 = (short) i3;
        System.out.println("int (1000) → short: " + s3);
        
        // int -> short (переполнение)
        int i4 = 100_000;
        short s4 = (short) i4;
        System.out.println("int (100000) → short: " + s4 + " (ПЕРЕПОЛНЕНИЕ)");
        System.out.println();
    }
    
    static void demo_double_to_long() {
        System.out.println("=== СУЖЕНИЕ: double → long ===\n");
        
        // Нормальное преобразование
        double d1 = 123.456;
        long l1 = (long) d1;
        
        System.out.println("Исходное значение (double): " + d1);
        System.out.println("После преобразования (long): " + l1);
        System.out.println("Дробная часть отсекается (.456 удалена)");
        System.out.println();
        
        // Очень большое число
        double d2 = 9_223_372_036_854_775_807.0;  // Близко к Long.MAX_VALUE
        long l2 = (long) d2;
        
        System.out.println("Исходное значение (double): " + d2);
        System.out.println("После преобразования (long): " + l2);
        System.out.println("Long.MAX_VALUE: " + Long.MAX_VALUE);
        System.out.println();
    }
    
    public static void main(String[] args) {
        demo_double_to_float();
        System.out.println("=".repeat(80) + "\n");
        
        demo_float_to_long();
        System.out.println("=".repeat(80) + "\n");
        
        demo_long_to_int();
        System.out.println("=".repeat(80) + "\n");
        
        demo_long_to_short();
        System.out.println("=".repeat(80) + "\n");
        
        demo_long_to_byte();
        System.out.println("=".repeat(80) + "\n");
        
        demo_int_to_byte_short();
        System.out.println("=".repeat(80) + "\n");
        
        demo_double_to_long();
        System.out.println("=".repeat(80) + "\n");
    }
}
