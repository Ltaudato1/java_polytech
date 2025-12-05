package package2;

import package1.ParentClass;

public class AnotherPackageClass {
    public void demonstrateAccess() {
        ParentClass parent = new ParentClass();
        
        System.out.println("\n=== Доступ из класса в другом пакете (не наследника) ===");
        
        // Доступ только к public членам
        System.out.println("publicField: " + parent.publicField);        // OK
        // System.out.println("protectedField: " + parent.protectedField); // ОШИБКА: protected
        // System.out.println("defaultField: " + parent.defaultField);    // ОШИБКА: default
        // System.out.println("privateField: " + parent.privateField);    // ОШИБКА: private
        
        parent.publicMethod();     // OK
        // parent.protectedMethod(); // ОШИБКА: protected
        // parent.defaultMethod();   // ОШИБКА: default
        // parent.privateMethod();   // ОШИБКА: private
        
        // Создание объектов
        new ParentClass();           // OK - public конструктор
        // new ParentClass(1);       // ОШИБКА: protected конструктор
        // new ParentClass("test");  // ОШИБКА: default конструктор
        // new ParentClass(true);    // ОШИБКА: private конструктор
    }
}