package package2;

import package1.ParentClass;

public class ChildClass extends ParentClass {
    public void demonstrateAccess() {
        System.out.println("\n=== Доступ из класса-наследника в другом пакете ===");
        
        // Доступ через наследование
        System.out.println("publicField: " + publicField);           // OK - унаследовано
        System.out.println("protectedField: " + protectedField);     // OK - унаследовано
        // System.out.println("defaultField: " + defaultField);      // ОШИБКА: default (не унаследовано)
        // System.out.println("privateField: " + privateField);      // ОШИБКА: private (не унаследовано)
        
        // Вызов методов
        publicMethod();        // OK - унаследовано
        protectedMethod();     // OK - унаследовано
        // defaultMethod();    // ОШИБКА: default (не унаследовано)
        // privateMethod();    // ОШИБКА: private (не унаследовано)
        
        // Через ссылку на родителя
        ParentClass parent = new ParentClass();
        System.out.println("\nЧерез ссылку на родителя:");
        System.out.println("publicField: " + parent.publicField);        // OK
        // System.out.println("protectedField: " + parent.protectedField); // ОШИБКА: protected через ссылку
        // System.out.println("defaultField: " + parent.defaultField);    // ОШИБКА: default
        // System.out.println("privateField: " + parent.privateField);    // ОШИБКА: private
        
        parent.publicMethod();     // OK
        // parent.protectedMethod(); // ОШИБКА: protected через ссылку
        // parent.defaultMethod();   // ОШИБКА: default
        // parent.privateMethod();   // ОШИБКА: private
    }
    
    // Переопределение protected метода
    @Override
    protected void protectedMethod() {
        System.out.println("protected метод ChildClass (переопределен)");
        // Можно вызвать родительский метод
        super.protectedMethod();
    }

    public void showProtectedViaPublic() {
        System.out.println("Вызываем protected метод внутри public метода:");
        protectedMethod();  // Это работает внутри класса-наследника
    }
}