public class FinalTask {
    
    // ========== ВАРИАНТ 1: Инициализация при объявлении ==========
    public static class Example1 {
        public final int a = 10;
    }
    
    // ========== ВАРИАНТ 2: Инициализация в блоке инициализации ==========
    public static class Example2 {
        public final int a;
        
        // Блок инициализации экземпляра
        {
            a = 20;
        }
    }
    
    // ========== ВАРИАНТ 3: Инициализация в конструкторе без параметров ==========
    public static class Example3 {
        public final int a;
        
        public Example3() {
            a = 30;
        }
    }
    
    // ========== ВАРИАНТ 4: Инициализация через параметр конструктора ==========
    public static class Example4 {
        public final int a;
        
        public Example4(int value) {
            a = value;
        }
    }
    
    // ========== ВАРИАНТ 5: Инициализация через вычисление в конструкторе ==========
    public static class Example5 {
        public final int a;
        
        public Example5() {
            a = calculateValue();
        }
        
        private int calculateValue() {
            return 5 * 10;
        }
    }
    
    // ========== ВАРИАНТ 6: Инициализация через статический метод ==========
    public static class Example6 {
        public final int a = getInitialValue();
        
        private static int getInitialValue() {
            return 60;
        }
    }
    
    // ========== ВАРИАНТ 7: Инициализация в нескольких конструкторах ==========
    public static class Example7 {
        public final int a;
        
        // Конструктор 1
        public Example7() {
            a = 70;
        }
        
        // Конструктор 2
        public Example7(boolean flag) {
            a = flag ? 700 : 701;
        }
    }
    
    // ========== ВАРИАНТ 8: Инициализация с использованием других final полей ==========
    public static class Example8 {
        public final int x = 10;
        public final int y = 20;
        public final int a = x + y; // 30
    }
    
    // ========== MAIN: Демонстрация всех вариантов ==========
    public static void main(String[] args) {
        System.out.println("=== ВСЕ СПОСОБЫ ИНИЦИАЛИЗАЦИИ FINAL ПОЛЯ ===\n");
        
        // 1. При объявлении
        Example1 ex1 = new Example1();
        System.out.println("1. При объявлении: a = " + ex1.a);
        
        // 2. В блоке инициализации
        Example2 ex2 = new Example2();
        System.out.println("2. В блоке инициализации: a = " + ex2.a);
        
        // 3. В конструкторе без параметров
        Example3 ex3 = new Example3();
        System.out.println("3. В конструкторе без параметров: a = " + ex3.a);
        
        // 4. Через параметр конструктора
        Example4 ex4 = new Example4(40);
        System.out.println("4. Через параметр конструктора: a = " + ex4.a);
        
        // 5. Через вычисление в конструкторе
        Example5 ex5 = new Example5();
        System.out.println("5. Через вычисление в конструкторе: a = " + ex5.a);
        
        // 6. Через статический метод
        Example6 ex6 = new Example6();
        System.out.println("6. Через статический метод: a = " + ex6.a);
        
        // 7. В нескольких конструкторах
        Example7 ex7a = new Example7();
        Example7 ex7b = new Example7(true);
        System.out.println("7.1 В конструкторе без параметров: a = " + ex7a.a);
        System.out.println("7.2 В конструкторе с параметром: a = " + ex7b.a);
        
        // 8. С использованием других final полей
        Example8 ex8 = new Example8();
        System.out.println("8. С использованием других final полей: a = " + ex8.a);
        
    }
    
    // ========== ДОПОЛНИТЕЛЬНО: static final поля ==========
    public static class StaticFinalExample {
        // Статическое final поле
        public static final int STATIC_CONSTANT;
        
        // Статический блок инициализации
        static {
            STATIC_CONSTANT = 1000;
        }
        
        // Или при объявлении
        public static final int ANOTHER_CONSTANT = 2000;
    }
}