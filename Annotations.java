import java.lang.annotation.*;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

// ===== 1. Аннотация @Override =====

class Animal {
    public void makeSound() {
        System.out.println("Животное издает звук");
    }
    
    public void eat() {
        System.out.println("Животное ест");
    }
}

class Dog extends Animal {
    // Корректное переопределение
    @Override
    public void makeSound() {
        System.out.println("Собака лает: Гав-гав!");
    }
    
    // Пример ошибки (раскомментировать для демонстрации):
    // @Override
    // public void makeNoise() {  // Ошибка: такого метода нет в родительском классе
    //     System.out.println("Шум");
    // }
}

// ===== 2. Аннотация @Deprecated =====

class Calculator {
    /**
     * Старый метод сложения
     * @deprecated используйте {@link #addNumbers(int...)} вместо этого
     */
    @Deprecated(since = "2.0", forRemoval = true)
    public int add(int a, int b) {
        return a + b;
    }
    
    public int addNumbers(int... numbers) {
        int sum = 0;
        for (int n : numbers) {
            sum += n;
        }
        return sum;
    }
}

// ===== 3. Аннотация @SuppressWarnings =====

class WarningDemo {
    // Подавление предупреждения о неиспользуемой переменной
    @SuppressWarnings("unused")
    private String unusedField = "Это поле не используется";
    
    // Подавление предупреждения о raw типах
    @SuppressWarnings("rawtypes")
    public List getRawList() {
        return new ArrayList();
    }
    
    // Подавление нескольких предупреждений
    @SuppressWarnings({"unchecked", "deprecation"})
    public void multipleWarnings() {
        List rawList = new ArrayList();
        rawList.add("test");  // unchecked
        
        Calculator calc = new Calculator();
        calc.add(5, 3);  // deprecation
    }
}


// Демонстрационный класс
public class Annotations {
    public static void main(String[] args) {
        System.out.println("=== 1. Демонстрация @Override ===");
        Dog dog = new Dog();
        dog.makeSound();  // Вызов переопределенного метода
        dog.eat();        // Вызов унаследованного метода
        
        System.out.println("\n=== 2. Демонстрация @Deprecated ===");
        Calculator calc = new Calculator();
        
        // Вызов устаревшего метода (вызовет предупреждение компилятора)
        // При компиляции с флагом -Xlint:deprecation будет предупреждение
        int result = calc.add(5, 3);
        System.out.println("Устаревший метод вернул: " + result);
        
        // Использование нового метода
        int newResult = calc.addNumbers(5, 3, 2, 1);
        System.out.println("Новый метод вернул: " + newResult);
        
        System.out.println("\n=== 3. Демонстрация @SuppressWarnings ===");
        WarningDemo warningDemo = new WarningDemo();
        warningDemo.multipleWarnings();
    }
}