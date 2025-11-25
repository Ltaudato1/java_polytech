/**
 * Примеры примитивных типов данных в Java
 * 
 * Java имеет 8 примитивных типов:
 * - 4 целочисленных: byte, short, int, long
 * - 2 вещественных: float, double
 * - 1 логический: boolean
 * - 1 символьный: char
 */

public class AllDataTypesExample {
    
    // Примитивные типы (значения по умолчанию)
    private byte byteValue;       // 0
    private short shortValue;     // 0
    private int intValue;         // 0
    private long longValue;       // 0L
    private float floatValue;     // 0.0f
    private double doubleValue;   // 0.0
    private boolean boolValue;    // false
    private char charValue;       // '\u0000'
    
    static void demonstrateZeroValues() {
        System.out.println("=== ПРИМИТИВНЫЕ ТИПЫ - НУЛЕВЫЕ ЗНАЧЕНИЯ ===\n");
        
        byte byteVar = 0;
        short shortVar = 0;
        int intVar = 0;
        long longVar = 0L;
        float floatVar = 0.0f;
        double doubleVar = 0.0;
        boolean boolVar = false;
        char charVar = '\u0000';  // нулевой символ
        
        System.out.println("byte:       " + byteVar);
        System.out.println("short:      " + shortVar);
        System.out.println("int:        " + intVar);
        System.out.println("long:       " + longVar);
        System.out.println("float:      " + floatVar);
        System.out.println("double:     " + doubleVar);
        System.out.println("boolean:    " + boolVar);
        System.out.println("char:       '" + charVar + "' (код: " + (int)charVar + ")");
        System.out.println();
    }
    
    static void demonstratePrimitiveValues() {
        System.out.println("=== ПРИМИТИВНЫЕ ТИПЫ - ПРИМЕРЫ ЗНАЧЕНИЙ ===\n");
        
        byte byteVar = 127;
        short shortVar = 32767;
        int intVar = 2_147_483_647;
        long longVar = 9_223_372_036_854_775_807L;
        float floatVar = 3.14f;
        double doubleVar = 3.14159265359;
        boolean trueBool = true;
        boolean falseBool = false;
        char charVar = 'A';
        char charVar2 = '中';
        
        System.out.println("Целочисленные типы (максимальные значения):");
        System.out.println("byte:       " + byteVar);
        System.out.println("short:      " + shortVar);
        System.out.println("int:        " + intVar);
        System.out.println("long:       " + longVar);
        System.out.println();
        
        System.out.println("Вещественные типы:");
        System.out.println("float:      " + floatVar);
        System.out.println("double:     " + doubleVar);
        System.out.println();
        
        System.out.println("Логический тип:");
        System.out.println("boolean:    " + trueBool + " или " + falseBool);
        System.out.println();
        
        System.out.println("Символьный тип:");
        System.out.println("char:       '" + charVar + "' (латинская буква A, код: " + (int)charVar + ")");
        System.out.println("char:       '" + charVar2 + "' (китайский символ, код: " + (int)charVar2 + ")");
        System.out.println();
    }
    
    static void demonstrateDefaultFieldValues() {
        System.out.println("=== ЗНАЧЕНИЯ ПОЛЕЙ КЛАССА ПО УМОЛЧАНИЮ ===\n");
        
        AllDataTypesExample example = new AllDataTypesExample();
        
        System.out.println("byte:       " + example.byteValue);
        System.out.println("short:      " + example.shortValue);
        System.out.println("int:        " + example.intValue);
        System.out.println("long:       " + example.longValue);
        System.out.println("float:      " + example.floatValue);
        System.out.println("double:     " + example.doubleValue);
        System.out.println("boolean:    " + example.boolValue);
        System.out.println("char:       '" + example.charValue + "' (код: " + (int)example.charValue + ")");
        System.out.println();
    }
    
    static void demonstrateRanges() {
        System.out.println("=== ДИАПАЗОНЫ ТИПОВ ДАННЫХ ===\n");
        
        System.out.println("Целочисленные типы:");
        System.out.println("byte:       " + Byte.MIN_VALUE + " до " + Byte.MAX_VALUE);
        System.out.println("short:      " + Short.MIN_VALUE + " до " + Short.MAX_VALUE);
        System.out.println("int:        " + Integer.MIN_VALUE + " до " + Integer.MAX_VALUE);
        System.out.println("long:       " + Long.MIN_VALUE + " до " + Long.MAX_VALUE);
        System.out.println();
        
        System.out.println("Вещественные типы:");
        System.out.println("float:      " + Float.MIN_VALUE + " до " + Float.MAX_VALUE);
        System.out.println("double:     " + Double.MIN_VALUE + " до " + Double.MAX_VALUE);
        System.out.println();
        
        System.out.println("Символьный тип:");
        System.out.println("char:       " + (int)Character.MIN_VALUE + " до " + (int)Character.MAX_VALUE);
        System.out.println();
    }
    
    public static void main(String[] args) {
        demonstrateZeroValues();
        System.out.println("=".repeat(80) + "\n");
        
        demonstratePrimitiveValues();
        System.out.println("=".repeat(80) + "\n");
        
        demonstrateDefaultFieldValues();
        System.out.println("=".repeat(80) + "\n");
        
        demonstrateRanges();
        System.out.println("=".repeat(80) + "\n");
    }
}
