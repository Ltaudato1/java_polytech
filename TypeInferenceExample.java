/**
 * Type Inference (Вывод типов) в Java
 * 
 * Type Inference - это механизм, который позволяет компилятору автоматически
 * определять тип переменной на основе контекста и присвоенного ей значения.
 * 
 * Ключевое слово 'var' (Java 10+):
 * - Позволяет объявлять локальные переменные без явного указания типа
 * - Компилятор автоматически определяет тип переменной
 * - Тип определяется один раз при инициализации и не может измениться
 * - Работает только с локальными переменными (не работает для полей класса)
 */

public class TypeInferenceExample {
    static void demo_primitives() {
        System.out.println("=== TYPE INFERENCE С ПРИМИТИВНЫМИ ТИПАМИ ===\n");
        
        // Вместо: int x = 10;
        var x = 10;
        System.out.println("var x = 10;");
        System.out.println("Определённый тип: int");
        System.out.println("Значение: " + x);
        System.out.println();
        
        // Вместо: double pi = 3.14159;
        var pi = 3.14159;
        System.out.println("var pi = 3.14159;");
        System.out.println("Определённый тип: double");
        System.out.println("Значение: " + pi);
        System.out.println();
        
        // Вместо: long largeNumber = 9_999_999_999L;
        var largeNumber = 9_999_999_999L;
        System.out.println("var largeNumber = 9_999_999_999L;");
        System.out.println("Определённый тип: long");
        System.out.println("Значение: " + largeNumber);
        System.out.println();
        
        // Вместо: boolean isActive = true;
        var isActive = true;
        System.out.println("var isActive = true;");
        System.out.println("Определённый тип: boolean");
        System.out.println("Значение: " + isActive);
        System.out.println();
        
        // Вместо: char grade = 'A';
        var grade = 'A';
        System.out.println("var grade = 'A';");
        System.out.println("Определённый тип: char");
        System.out.println("Значение: " + grade);
        System.out.println();
    }
    
    static void demo_string() {
        System.out.println("=== TYPE INFERENCE СО STRING ===\n");
        
        // Вместо: String name = "Александр";
        var name = "Александр";
        System.out.println("var name = \"Александр\";");
        System.out.println("Определённый тип: String");
        System.out.println("Значение: " + name);
        System.out.println();
        
        // Конкатенация
        var greeting = "Привет, " + name + "!";
        System.out.println("var greeting = \"Привет, \" + name + \"!\";");
        System.out.println("Определённый тип: String");
        System.out.println("Значение: " + greeting);
        System.out.println();
    }
    
    public static void main(String[] args) {
        demo_primitives();
        System.out.println("=".repeat(80) + "\n");
        
        demo_string();
        System.out.println("=".repeat(80) + "\n");
    }
}
