// Практика #1: Пример перегруженных методов
class Calculator {
    // Перегруженные методы с разными параметрами
    public int add(int a, int b) {
        return a + b;
    }
    
    public int add(int a, int b, int c) {
        return a + b + c;
    }
    
    public double add(double a, double b) {
        return a + b;
    }
}

// Практика #2: Пример переопределенного метода
class Animal {
    public String makeSound() {
        return "Животное издает звук";
    }
}

class Dog extends Animal {
    // Переопределение метода с тем же возвращаемым типом
    @Override
    public String makeSound() {
        return "Собака лает: Гав-гав!";
    }
    
    // Попытка переопределить с другим возвращаемым типом вызовет ошибку компиляции:
    // @Override
    // public int makeSound() {  // Ошибка: тип возвращаемого значения несовместим
    //     return 5;
    // }
}

// Практика #3: Пример, когда @Override помогает обнаружить ошибку
class BaseClass {
    public void showMessage(String text) {
        System.out.println("Сообщение: " + text);
    }
}

class DerivedClass extends BaseClass {
    // Ошибка в написании имени метода (showMessages вместо showMessage)
    // Без @Override компилятор не покажет ошибку, создаст новый метод
    // С @Override компилятор сразу укажет, что метод не переопределяет существующий
    
    // @Override  // Раскомментируйте, чтобы увидеть ошибку компиляции
    public void showMessages(String text) {  // Опечатка: лишняя "s" в имени
        System.out.println("Производный класс: " + text);
    }
}

// Демонстрация
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Практика #1: Перегруженные методы ===");
        Calculator calc = new Calculator();
        System.out.println("calc.add(2, 3) = " + calc.add(2, 3));
        System.out.println("calc.add(2, 3, 4) = " + calc.add(2, 3, 4));
        System.out.println("calc.add(2.5, 3.7) = " + calc.add(2.5, 3.7));
        
        System.out.println("\n=== Практика #2: Переопределенный метод ===");
        Animal animal = new Animal();
        Dog dog = new Dog();
        System.out.println("animal.makeSound() = " + animal.makeSound());
        System.out.println("dog.makeSound() = " + dog.makeSound());
        
        // Демонстрация полиморфизма
        Animal polyDog = new Dog();
        System.out.println("polyDog.makeSound() = " + polyDog.makeSound());
        
        System.out.println("\n=== Практика #3: Польза @Override ===");
        BaseClass base = new BaseClass();
        DerivedClass derived = new DerivedClass();
        
        base.showMessage("Привет");
        derived.showMessages("Привет"); // Вызовется метод DerivedClass, но это не переопределение
        
        // Демонстрация проблемы: если вызвать через ссылку на базовый класс
        BaseClass ref = new DerivedClass();
        ref.showMessage("Тест"); // Вызовется метод BaseClass, а не DerivedClass
        // Это происходит потому что DerivedClass.showMessages не переопределяет BaseClass.showMessage
    }
}