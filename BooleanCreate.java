public class BooleanCreate {
    public static void main(String[] args) {
        System.out.println("=== Все способы создания экземпляра класса Boolean ===\n");
        
        System.out.println("=== СПОСОБ 1: Использование конструктора (устаревший способ) ===");
        System.out.println("Примечание: Конструкторы Boolean deprecated начиная с Java 9");
        
        // 1.1 Конструктор с boolean аргументом
        Boolean bool1 = new Boolean(true);
        System.out.println("1.1 new Boolean(true) = " + bool1 + 
                          " (класс: " + bool1.getClass().getSimpleName() + ")");
        
        // 1.2 Конструктор со String аргументом
        Boolean bool2 = new Boolean("true");
        System.out.println("1.2 new Boolean(\"true\") = " + bool2);
        
        Boolean bool3 = new Boolean("false");
        System.out.println("1.3 new Boolean(\"false\") = " + bool3);
        
        Boolean bool4 = new Boolean("TRUE"); // нечувствителен к регистру
        System.out.println("1.4 new Boolean(\"TRUE\") = " + bool4);
        
        Boolean bool5 = new Boolean("anything else"); // любая другая строка даст false
        System.out.println("1.5 new Boolean(\"anything else\") = " + bool5);
        
        System.out.println("\n=== СПОСОБ 2: Статический метод valueOf() (рекомендуемый) ===");
        
        // 2.1 valueOf(boolean)
        Boolean bool6 = Boolean.valueOf(true);
        System.out.println("2.1 Boolean.valueOf(true) = " + bool6);
        
        Boolean bool7 = Boolean.valueOf(false);
        System.out.println("2.2 Boolean.valueOf(false) = " + bool7);
        
        // 2.2 valueOf(String)
        Boolean bool8 = Boolean.valueOf("true");
        System.out.println("2.3 Boolean.valueOf(\"true\") = " + bool8);
        
        Boolean bool9 = Boolean.valueOf("false");
        System.out.println("2.4 Boolean.valueOf(\"false\") = " + bool9);
        
        Boolean bool10 = Boolean.valueOf("TRUE");
        System.out.println("2.5 Boolean.valueOf(\"TRUE\") = " + bool10);
        
        Boolean bool11 = Boolean.valueOf("True");
        System.out.println("2.6 Boolean.valueOf(\"True\") = " + bool11);
        
        Boolean bool12 = Boolean.valueOf("anything");
        System.out.println("2.7 Boolean.valueOf(\"anything\") = " + bool12);
        
        Boolean bool13 = Boolean.valueOf(""); // пустая строка
        System.out.println("2.8 Boolean.valueOf(\"\") = " + bool13);
        
        Boolean bool14 = Boolean.valueOf(null); // null
        System.out.println("2.9 Boolean.valueOf(null) = " + bool14);
        
        System.out.println("\n=== СПОСОБ 3: Автоупаковка (autoboxing) ===");
        
        // 3.1 Прямая автоупаковка
        Boolean bool15 = true; // автоупаковка примитива boolean в объект Boolean
        System.out.println("3.1 Boolean bool15 = true; -> " + bool15);
        
        Boolean bool16 = false;
        System.out.println("3.2 Boolean bool16 = false; -> " + bool16);
        
        // 3.2 Автоупаковка через присваивание
        boolean primitive = true;
        Boolean bool17 = primitive; // автоупаковка
        System.out.println("3.3 boolean primitive = true; Boolean bool17 = primitive; -> " + bool17);
        
        System.out.println("\n=== СПОСОБ 4: Использование parseBoolean() с последующей упаковкой ===");
        
        // 4.1 parseBoolean() возвращает примитив boolean
        boolean parsed1 = Boolean.parseBoolean("true");
        Boolean bool18 = parsed1; // автоупаковка
        System.out.println("4.1 Boolean.parseBoolean(\"true\") -> " + parsed1 + 
                          ", затем упаковка -> " + bool18);
        
        // 4.2 Комбинированный вариант
        Boolean bool19 = Boolean.parseBoolean("false");
        System.out.println("4.2 Boolean bool19 = Boolean.parseBoolean(\"false\"); -> " + bool19);
        
        Boolean bool20 = Boolean.parseBoolean("yes"); // вернет false
        System.out.println("4.3 Boolean.parseBoolean(\"yes\") -> " + bool20);
        
        System.out.println("\n=== СПОСОБ 5: Получение из статических констант класса Boolean ===");
        
        // 5.1 Использование предопределенных констант
        Boolean bool21 = Boolean.TRUE;
        System.out.println("5.1 Boolean.TRUE = " + bool21 + 
                          " (синглтон, один объект на все приложение)");
        
        Boolean bool22 = Boolean.FALSE;
        System.out.println("5.2 Boolean.FALSE = " + bool22 + 
                          " (синглтон, один объект на все приложение)");
        
        // Проверка, что это один и тот же объект
        System.out.println("\nПроверка, что Boolean.TRUE и Boolean.valueOf(true) - один объект:");
        System.out.println("Boolean.TRUE == Boolean.valueOf(true): " + (Boolean.TRUE == Boolean.valueOf(true)));
        System.out.println("Boolean.FALSE == Boolean.valueOf(false): " + (Boolean.FALSE == Boolean.valueOf(false)));
        
        System.out.println("\n=== СПОСОБ 6: Через логические операции ===");
        
        // 6.1 Результат логических операций
        Boolean bool23 = (10 > 5); // результат сравнения упаковывается в Boolean
        System.out.println("6.1 Boolean bool23 = (10 > 5); -> " + bool23);
        
        Boolean bool24 = ("hello".equals("world"));
        System.out.println("6.2 Boolean bool24 = (\"hello\".equals(\"world\")); -> " + bool24);
        
        // 6.2 Использование тернарного оператора
        int x = 10;
        Boolean bool25 = (x > 0) ? Boolean.TRUE : Boolean.FALSE;
        System.out.println("6.3 (x > 0) ? Boolean.TRUE : Boolean.FALSE; -> " + bool25);
        
        // Более короткая форма
        Boolean bool26 = x > 0;
        System.out.println("6.4 Boolean bool26 = x > 0; -> " + bool26);
        
        System.out.println("\n=== СПОСОБ 7: Через рефлексию (не рекомендуется) ===");
        
        try {
            // 7.1 Создание через рефлексию
            Class<?> boolClass = Class.forName("java.lang.Boolean");
            Boolean bool27 = (Boolean) boolClass.getConstructor(boolean.class).newInstance(true);
            System.out.println("7.1 Рефлексия: newInstance(true) = " + bool27);
            
            Boolean bool28 = (Boolean) boolClass.getConstructor(String.class).newInstance("false");
            System.out.println("7.2 Рефлексия: newInstance(\"false\") = " + bool28);
        } catch (Exception e) {
            System.out.println("7. Рефлексия не удалась: " + e.getClass().getSimpleName());
        }
        
        System.out.println("\n=== СПОСОБ 8: Десериализация ===");
        
        // 8.1 Сериализация и десериализация
        try {
            Boolean original = Boolean.TRUE;
            // Сериализуем
            java.io.ByteArrayOutputStream bos = new java.io.ByteArrayOutputStream();
            java.io.ObjectOutputStream oos = new java.io.ObjectOutputStream(bos);
            oos.writeObject(original);
            oos.flush();
            
            // Десериализуем
            java.io.ByteArrayInputStream bis = new java.io.ByteArrayInputStream(bos.toByteArray());
            java.io.ObjectInputStream ois = new java.io.ObjectInputStream(bis);
            Boolean bool29 = (Boolean) ois.readObject();
            
            System.out.println("8.1 Десериализация Boolean.TRUE = " + bool29);
            System.out.println("   original == bool29: " + (original == bool29)); // true, так как это синглтон
        } catch (Exception e) {
            System.out.println("8. Десериализация не удалась: " + e.getClass().getSimpleName());
        }
        
        System.out.println("\n=== СПОСОБ 9: Из массива Boolean ===");
        
        // 9.1 Получение из массива
        Boolean[] boolArray = {true, false, true};
        Boolean bool30 = boolArray[0];
        System.out.println("9.1 Из массива: boolArray[0] = " + bool30);
        
        System.out.println("\n=== Демонстрация особенностей ===");
        
        System.out.println("\n1. Сравнение объектов Boolean:");
        Boolean a = new Boolean(true);  // новый объект
        Boolean b = new Boolean(true);  // другой новый объект
        Boolean c = Boolean.valueOf(true); // может вернуть существующий объект
        Boolean d = Boolean.valueOf(true); // может вернуть тот же объект, что и c
        
        System.out.println("new Boolean(true) == new Boolean(true): " + (a == b)); // false
        System.out.println("Boolean.valueOf(true) == Boolean.valueOf(true): " + (c == d)); // true
        System.out.println("Boolean.valueOf(true) == Boolean.TRUE: " + (c == Boolean.TRUE)); // true
        
        System.out.println("\n2. Использование equals():");
        System.out.println("new Boolean(true).equals(new Boolean(true)): " + a.equals(b)); // true
        System.out.println("Boolean.valueOf(true).equals(Boolean.TRUE): " + c.equals(Boolean.TRUE)); // true
        
        System.out.println("\n3. Преобразование строк (чувствительность к регистру):");
        String[] testStrings = {"true", "TRUE", "True", "false", "FALSE", "False", "yes", "no", "1", "0", ""};
        
        System.out.println("Строка\t\t| parseBoolean()\t| valueOf()\t| Конструктор");
        System.out.println("------------|---------------|---------------|-------------");
        for (String str : testStrings) {
            boolean parsed = Boolean.parseBoolean(str);
            Boolean valueOf = Boolean.valueOf(str);
            Boolean constructor = new Boolean(str);
            System.out.printf("%-10s\t| %-13s\t| %-13s\t| %s%n", 
                str, parsed, valueOf, constructor);
        }
    }
}