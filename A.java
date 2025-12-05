public class A {
    public static int a = 1;
    public static int b;

    public static void printVars() {
        System.out.println(a);
        System.out.println(b);
    }

    public static void main(String[] args) {
        System.out.println("=== Все варианты вызова метода printVars() ===\n");
        
        // 1. Прямой вызов из того же класса (если main был в классе A), иначе нужно делать import
        printVars();
        
        // 2. Вызов по имени класса
        System.out.println("1. Вызов по имени класса:");
        A.printVars();
        
        // 3. Вызов через экземпляр класса
        System.out.println("\n2. Вызов через экземпляр класса:");
        A obj1 = new A();
        obj1.printVars();
        
        // 4. Вызов через анонимный экземпляр
        System.out.println("\n3. Вызов через анонимный экземпляр:");
        new A().printVars();
        
        // 5. Вызов через наследование
        System.out.println("\n4. Вызов через наследование:");
        class B extends A {
            void test() {
                printVars();  // Можно вызывать напрямую
            }
        }
        
        B b = new B();
        b.test();
        
        // 6. Вызов через ссылку на экземпляр (полиморфизм)
        System.out.println("\n5. Вызов через полиморфную ссылку:");
        A polyRef = new A();
        polyRef.printVars();
        
        // 7. Через null-ссылку (работает для статических методов!)
        System.out.println("\n7. Вызов через null-ссылку:");
        A nullRef = null;
        nullRef.printVars();  // Не вызовет NullPointerException!
        
        // 8. Через Reflection API
        System.out.println("\n8. Вызов через Reflection API:");
        try {
            Class<?> clazz = Class.forName("A");
            clazz.getMethod("printVars").invoke(null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}