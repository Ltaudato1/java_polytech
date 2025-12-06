public class OuterClass {
    // Поля внешнего класса с разными спецификаторами доступа
    private String privateOuterField = "private поле внешнего класса";
    String defaultOuterField = "default поле внешнего класса";
    protected String protectedOuterField = "protected поле внешнего класса";
    public String publicOuterField = "public поле внешнего класса";
    
    // ===== Практика #1: Внутренние классы с разными спецификаторами доступа =====
    
    // 1. private внутренний класс (доступен только внутри OuterClass)
    private class PrivateInnerClass {
        private String innerField = "private внутренний класс";
        
        public void showAccess() {
            System.out.println("Из PrivateInnerClass:");
            // Внутренний класс имеет доступ ко всем полям внешнего класса
            System.out.println("  Могу читать privateOuterField: " + privateOuterField);
        }
    }
    
    // 2. default (package-private) внутренний класс
    class DefaultInnerClass {
        String innerField = "default внутренний класс";
        
        public void showAccess() {
            System.out.println("Из DefaultInnerClass:");
            System.out.println("  Могу читать defaultOuterField: " + defaultOuterField);
        }
    }
    
    // 3. protected внутренний класс
    protected class ProtectedInnerClass {
        protected String innerField = "protected внутренний класс";
        
        public void showAccess() {
            System.out.println("Из ProtectedInnerClass:");
            System.out.println("  Могу читать protectedOuterField: " + protectedOuterField);
        }
    }
    
    // 4. public внутренний класс
    public class PublicInnerClass {
        public String innerField = "public внутренний класс";
        
        public void showAccess() {
            System.out.println("Из PublicInnerClass:");
            System.out.println("  Могу читать publicOuterField: " + publicOuterField);
        }
    }
    
    // ===== Практика #2: Доступ внутреннего класса к полям внешнего =====
    
    public void demonstrateInnerToOuterAccess() {
        System.out.println("\n=== Практика #2: Доступ внутреннего класса к внешнему ===");
        
        // Создаем экземпляры внутренних классов
        PrivateInnerClass privateInner = new PrivateInnerClass();
        DefaultInnerClass defaultInner = new DefaultInnerClass();
        ProtectedInnerClass protectedInner = new ProtectedInnerClass();
        PublicInnerClass publicInner = new PublicInnerClass();
        
        // Все внутренние классы имеют доступ к ВСЕМ полям внешнего класса
        // независимо от спецификаторов доступа полей внешнего класса
        
        privateInner.showAccess();
        defaultInner.showAccess();
        protectedInner.showAccess();
        publicInner.showAccess();
        
        // Демонстрация прямого доступа из методов внутренних классов
        System.out.println("\nПрямой доступ из методов внутренних классов:");
        
        // Внутренний класс может обращаться даже к private полям внешнего класса
        System.out.println("Из метода внешнего класса, через внутренний:");
        System.out.println("  privateInner может получить privateOuterField: " + 
                          getPrivateFieldViaInner(privateInner));
    }
    
    private String getPrivateFieldViaInner(PrivateInnerClass inner) {
        // Внутренний класс может передавать данные из private полей внешнего класса
        // через свои методы
        return privateOuterField;
    }
    
    // ===== Практика #3: Доступ внешнего класса к полям внутреннего =====
    
    public void demonstrateOuterToInnerAccess() {
        System.out.println("\n=== Практика #3: Доступ внешнего класса к внутреннему ===");
        
        // Внешний класс имеет доступ к внутренним классам согласно их спецификаторам
        
        // 1. Доступ к private внутреннему классу - только внутри OuterClass
        PrivateInnerClass privateInner = new PrivateInnerClass();
        System.out.println("1. Доступ к private внутреннему классу:");
        System.out.println("  Могу создать экземпляр и прочитать его поле: " + 
                          privateInner.innerField);
        
        // 2. Доступ к default внутреннему классу - внутри пакета
        DefaultInnerClass defaultInner = new DefaultInnerClass();
        System.out.println("2. Доступ к default внутреннему классу:");
        System.out.println("  Могу создать экземпляр и прочитать его поле: " + 
                          defaultInner.innerField);
        
        // 3. Доступ к protected внутреннему классу - внутри пакета и наследникам
        ProtectedInnerClass protectedInner = new ProtectedInnerClass();
        System.out.println("3. Доступ к protected внутреннему классу:");
        System.out.println("  Могу создать экземпляр и прочитать его поле: " + 
                          protectedInner.innerField);
        
        // 4. Доступ к public внутреннему классу - отовсюду
        PublicInnerClass publicInner = new PublicInnerClass();
        System.out.println("4. Доступ к public внутреннему классу:");
        System.out.println("  Могу создать экземпляр и прочитать его поле: " + 
                          publicInner.innerField);
        
        // Важно: доступ к полям внутреннего класса зависит от спецификаторов самих полей
        System.out.println("\nДоступ к полям внутренних классов с разными спецификаторами:");
        
        InnerWithVariousFields innerWithFields = new InnerWithVariousFields();
        
        // Внешний класс может обращаться к private полю внутреннего класса
        // потому что находится в том же классе
        System.out.println("  privateInnerField: " + innerWithFields.getPrivateField());
        
        // К полям с другими спецификаторами доступ тоже есть
        System.out.println("  defaultInnerField: " + innerWithFields.defaultInnerField);
        System.out.println("  protectedInnerField: " + innerWithFields.protectedInnerField);
        System.out.println("  publicInnerField: " + innerWithFields.publicInnerField);
    }
    
    // Внутренний класс с полями разных спецификаторов
    class InnerWithVariousFields {
        private String privateInnerField = "private поле внутреннего класса";
        String defaultInnerField = "default поле внутреннего класса";
        protected String protectedInnerField = "protected поле внутреннего класса";
        public String publicInnerField = "public поле внутреннего класса";
        
        // Геттер для private поля
        public String getPrivateField() {
            return privateInnerField;
        }
    }
    
    // ===== Основной метод для демонстрации =====
    
    public static void main(String[] args) {
        OuterClass outer = new OuterClass();
        
        // Создание внутренних классов извне (только для public и protected, если в том же пакете)
        System.out.println("=== Создание внутренних классов извне ===");
        
        // PublicInnerClass можно создать извне
        OuterClass.PublicInnerClass publicInner = outer.new PublicInnerClass();
        System.out.println("Создан public внутренний класс: " + publicInner.innerField);
        
        // ProtectedInnerClass можно создать в том же пакете
        OuterClass.ProtectedInnerClass protectedInner = outer.new ProtectedInnerClass();
        System.out.println("Создан protected внутренний класс: " + protectedInner.innerField);
        
        // DefaultInnerClass можно создать в том же пакете
        OuterClass.DefaultInnerClass defaultInner = outer.new DefaultInnerClass();
        System.out.println("Создан default внутренний класс: " + defaultInner.innerField);
        
        // PrivateInnerClass НЕЛЬЗЯ создать извне
        // OuterClass.PrivateInnerClass privateInner = outer.new PrivateInnerClass(); // Ошибка
        
        outer.demonstrateInnerToOuterAccess();
        outer.demonstrateOuterToInnerAccess();
        
        // Демонстрация из другого класса в том же пакете
        System.out.println("\n=== Демонстрация из другого класса в том же пакете ===");
        TestAccessFromOtherClass.test();
    }
}

// Класс для тестирования доступа из другого класса (в том же пакете)
class TestAccessFromOtherClass {
    public static void test() {
        OuterClass outer = new OuterClass();
        
        // В другом классе того же пакета:
        // 1. Можно создать public внутренний класс
        OuterClass.PublicInnerClass publicInner = outer.new PublicInnerClass();
        System.out.println("Из другого класса: создан public внутренний класс");
        
        // 2. Можно создать protected внутренний класс (в том же пакете)
        OuterClass.ProtectedInnerClass protectedInner = outer.new ProtectedInnerClass();
        System.out.println("Из другого класса: создан protected внутренний класс");
        
        // 3. Можно создать default внутренний класс (в том же пакете)
        OuterClass.DefaultInnerClass defaultInner = outer.new DefaultInnerClass();
        System.out.println("Из другого класса: создан default внутренний класс");
        
        // 4. НЕЛЬЗЯ создать private внутренний класс
        // OuterClass.PrivateInnerClass privateInner = outer.new PrivateInnerClass(); // Ошибка
        
        // Доступ к полям внутренних классов из другого класса
        System.out.println("Доступ к полю publicInner из другого класса: " + 
                          publicInner.innerField);
        
        // Для доступа к protected полю нужно наследование или быть в том же пакете
        System.out.println("Доступ к protected полю внутреннего класса: " + 
                          protectedInner.innerField);
    }
}