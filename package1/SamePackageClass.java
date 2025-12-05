package package1;

public class SamePackageClass {
    public void demonstrateAccess() {
        ParentClass parent = new ParentClass();
        
        System.out.println("\n=== Доступ из класса в том же пакете (package1) ===");
        
        // Доступ к полям
        System.out.println("publicField: " + parent.publicField);        // OK
        System.out.println("protectedField: " + parent.protectedField);  // OK
        System.out.println("defaultField: " + parent.defaultField);      // OK
        // System.out.println("privateField: " + parent.privateField);   // ОШИБКА: private
        
        // Доступ к методам
        parent.publicMethod();      // OK
        parent.protectedMethod();   // OK
        parent.defaultMethod();     // OK
        // parent.privateMethod();   // ОШИБКА: private
        
        // Создание объектов с разными конструкторами
        new ParentClass();           // OK - public конструктор
        new ParentClass(1);          // OK - protected конструктор
        new ParentClass("test");     // OK - default конструктор
        // new ParentClass(true);    // ОШИБКА: private конструктор
    }
}