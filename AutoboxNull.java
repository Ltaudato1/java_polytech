public class AutoboxNull {
    public static void main(String[] args) {
        System.out.println("=== Демонстрация NullPointerException при автоупаковке/автораспаковке ===\n");
        
        // 1. Основной пример: попытка распаковать null в примитив
        System.out.println("1. Попытка распаковать null-Integer в примитив int:");
        Integer nullInteger = null;
        try {
            int primitiveInt = nullInteger; // Автораспаковка null -> NullPointerException
            System.out.println("Успешно: " + primitiveInt);
        } catch (NullPointerException e) {
            System.out.println("NullPointerException: Нельзя распаковать null в примитив int");
        }
        
        // 2. Null в арифметических операциях
        System.out.println("\n2. Использование null в арифметической операции:");
        Integer x = null;
        try {
            int result = x + 10; // Автораспаковка null для сложения
            System.out.println("Успешно: " + result);
        } catch (NullPointerException e) {
            System.out.println("NullPointerException: Нельзя использовать null в арифметической операции");
        }
        
        // 3. Null в условном операторе (для Boolean)
        System.out.println("\n3. Попытка распаковать null-Boolean в условном операторе:");
        Boolean nullBoolean = null;
        try {
            if (nullBoolean) { // Автораспаковка null для условия
                System.out.println("Успешно: true");
            } else {
                System.out.println("Успешно: false");
            }
        } catch (NullPointerException e) {
            System.out.println("NullPointerException: Нельзя распаковать null в примитив boolean");
        }
        
        // 4. Null в методе, ожидающем примитив
        System.out.println("\n4. Передача null в метод, ожидающий примитив:");
        Integer nullParam = null;
        try {
            printPrimitive(nullParam); // Автораспаковка при вызове метода
        } catch (NullPointerException e) {
            System.out.println("NullPointerException: Нельзя передать null в метод, ожидающий int");
        }
        
        // 5. Null в сравнении с примитивом
        System.out.println("\n5. Сравнение null с примитивом:");
        Integer nullForComparison = null;
        try {
            boolean comparison = (nullForComparison == 5); // Автораспаковка для сравнения
            System.out.println("Успешно: " + comparison);
        } catch (NullPointerException e) {
            System.out.println("NullPointerException: Нельзя сравнивать null с примитивом");
        }
        
        // 6. Null в switch (автораспаковка)
        System.out.println("\n6. Использование null в switch:");
        Integer nullSwitch = null;
        try {
            switch (nullSwitch) { // Автораспаковка для switch
                case 1:
                    System.out.println("Успешно: 1");
                    break;
                default:
                    System.out.println("Успешно: default");
            }
        } catch (NullPointerException e) {
            System.out.println("NullPointerException: Нельзя использовать null в switch");
        }
    }
    
    private static void printPrimitive(int value) {
        System.out.println("Принято значение: " + value);
    }
}
