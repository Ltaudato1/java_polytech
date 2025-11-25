/**
 * Примеры использования перегруженного оператора + с типом String
 */

public class StringConcatenationExample {
    static void demoStringWithString() {
        System.out.println("=== String + String ===\n");
        
        String greeting = "Hello";
        String name = "World";
        
        String result = greeting + ", " + name + "!";
        System.out.println(result);
        System.out.println();
    }
    
    static void demoStringWithPrimitives() {
        System.out.println("=== String + Примитивные типы ===\n");
        
        String prefix = "Результат: ";
        
        byte b = 42;
        System.out.println(prefix + "byte = " + (prefix + b));
        
        short s = 1000;
        System.out.println(prefix + "short = " + (prefix + s));
        
        int i = 123456;
        System.out.println(prefix + "int = " + (prefix + i));
        
        long l = 9_223_372_036_854_775_807L;
        System.out.println(prefix + "long = " + (prefix + l));
        
        float f = 3.14159f;
        System.out.println(prefix + "float = " + (prefix + f));
        
        double d = 2.71828;
        System.out.println(prefix + "double = " + (prefix + d));
        
        boolean bool = true;
        System.out.println(prefix + "boolean = " + (prefix + bool));
        
        char c = 'Z';
        System.out.println(prefix + "char = " + (prefix + c));
        
        System.out.println();
    }
    
    static void demoNullConcatenation() {
        System.out.println("=== Конкатенация с null ===\n");
        
        String str = "Значение: ";
        String nullString = null;
        Object nullObject = null;
        
        // String + null преобразуется в "null"
        System.out.println(str + nullString);
        System.out.println(str + nullObject);
        
        System.out.println();
    }
    
    public static void main(String[] args) {
        demoStringWithString();
        System.out.println("=".repeat(70) + "\n");
        
        demoStringWithPrimitives();
        System.out.println("=".repeat(70) + "\n");
        
        demoNullConcatenation();
        System.out.println("=".repeat(70) + "\n");
    }
}
