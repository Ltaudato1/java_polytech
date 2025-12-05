import package1.ParentClass;
import package1.SamePackageClass;
import package2.ChildClass;
import package2.AnotherPackageClass;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Демонстрация спецификаторов доступа в Java ===\n");
        
        // 1. Демонстрация доступа внутри того же класса
        ParentClass parent = new ParentClass();
        parent.demonstratePrivateAccess();
        
        // 2. Демонстрация доступа из того же пакета
        SamePackageClass samePackage = new SamePackageClass();
        samePackage.demonstrateAccess();
        
        // 3. Демонстрация доступа из класса-наследника в другом пакете
        ChildClass child = new ChildClass();
        child.demonstrateAccess();
        
        // 4. Демонстрация доступа из другого пакета (не наследника)
        AnotherPackageClass anotherPackage = new AnotherPackageClass();
        anotherPackage.demonstrateAccess();
        
        // 5. Дополнительные демонстрации
        System.out.println("\n=== Дополнительные примеры ===");
        
        // public доступен везде
        System.out.println("\npublic доступен везде:");
        System.out.println("parent.publicField: " + parent.publicField);
        parent.publicMethod();
        
        // protected доступ через наследника - НЕВОЗМОЖЕН напрямую!
        // child.protectedMethod(); // ОШИБКА: protected метод доступен только в том же пакете или наследникам
        
        System.out.println("\n=== Важное замечание ===");
        System.out.println("protected метод НЕ может быть вызван напрямую из другого пакета,");
        System.out.println("даже через объект класса-наследника.");
        System.out.println("Но он доступен внутри класса-наследника (см. вывод выше).");
        
        // Демонстрация работы protected через public метод наследника
        System.out.println("\nДемонстрация protected через public метод наследника:");
        child.showProtectedViaPublic();
    }
}