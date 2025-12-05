public class InstanceofDemo {
    public static void main(String[] args) {
        System.out.println("=== Демонстрация оператора instanceof ===\n");
        
        // 1. Базовые примеры с иерархией классов
        System.out.println("1. Базовые примеры с иерархией классов:");
        
        // Создаем иерархию классов для демонстрации
        Object obj = new String("Hello");
        System.out.println("Object obj = new String(\"Hello\");");
        System.out.println("obj instanceof String: " + (obj instanceof String));
        System.out.println("obj instanceof Object: " + (obj instanceof Object));
        System.out.println("obj instanceof CharSequence: " + (obj instanceof CharSequence));
        
        // 2. Пример с наследованием
        System.out.println("\n2. Пример с наследованием:");
        
        Animal animal = new Dog();
        System.out.println("Animal animal = new Dog();");
        System.out.println("animal instanceof Dog: " + (animal instanceof Dog));
        System.out.println("animal instanceof Animal: " + (animal instanceof Animal));
        System.out.println("animal instanceof Object: " + (animal instanceof Object));
        
        // 3. Пример с интерфейсами
        System.out.println("\n3. Пример с интерфейсами:");
        
        Pet pet = new Cat();
        System.out.println("Pet pet = new Cat();");
        System.out.println("pet instanceof Cat: " + (pet instanceof Cat));
        System.out.println("pet instanceof Pet: " + (pet instanceof Pet));
        System.out.println("pet instanceof Animal: " + (pet instanceof Animal));
        
        // 4. Пример с несовместимыми типами
        System.out.println("\n4. Пример с несовместимыми типами:");
        
        String str = "Test";
        System.out.println("String str = \"Test\";");
        System.out.println("str instanceof String: " + (str instanceof String));
        System.out.println("str instanceof Object: " + (str instanceof Object));
        
        // Этот код вызовет ошибку компиляции - instanceof нельзя использовать
        // с несвязанными типами
        // System.out.println("str instanceof Integer: " + (str instanceof Integer));
        
        // Но можно проверить так:
        System.out.println("Проверка на несовместимый тип требует осторожности");
        
        // 5. Важный случай: instanceof с null
        System.out.println("\n5. Оператор instanceof с null-объектом:");
        
        String nullString = null;
        System.out.println("String nullString = null;");
        System.out.println("nullString instanceof String: " + (nullString instanceof String));
        System.out.println("nullString instanceof Object: " + (nullString instanceof Object));
        System.out.println("nullString instanceof CharSequence: " + (nullString instanceof CharSequence));
        
        // 6. Практическое использование instanceof
        System.out.println("\n6. Практическое использование instanceof:");
        
        Object[] objects = {"строка", 123, 45.67, new Dog(), null};
        
        for (int i = 0; i < objects.length; i++) {
            Object current = objects[i];
            System.out.print("\nЭлемент " + i + " (" + current + "): ");
            
            if (current instanceof String) {
                System.out.print("Это строка. Длина: " + ((String) current).length());
            } else if (current instanceof Integer) {
                System.out.print("Это целое число. Квадрат: " + ((Integer) current) * ((Integer) current));
            } else if (current instanceof Double) {
                System.out.print("Это дробное число. Округление: " + Math.round((Double) current));
            } else if (current instanceof Dog) {
                System.out.print("Это собака. Голос: ");
                ((Dog) current).makeSound();
            } else if (current == null) {
                System.out.print("Это null. instanceof всегда вернет false для любого типа.");
            }
        }
    }
}

// Вспомогательные классы для демонстрации
class Animal {
    public void makeSound() {
        System.out.println("Животное издает звук");
    }
}

class Dog extends Animal implements Pet {
    @Override
    public void makeSound() {
        System.out.println("Гав-гав!");
    }
    
    public void fetch() {
        System.out.println("Собака приносит палку");
    }
}

class Cat extends Animal implements Pet {
    @Override
    public void makeSound() {
        System.out.println("Мяу!");
    }
    
    public void purr() {
        System.out.println("Кошка мурлычет");
    }
}

interface Pet {
    void makeSound();
}