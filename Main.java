// Пример перегрузки методов (overloading)
class MathOperations {
    // Метод для сложения двух целых чисел
    public int add(int a, int b) {
        return a + b;
    }
    
    // Перегруженный метод для сложения трех целых чисел
    public int add(int a, int b, int c) {
        return a + b + c;
    }
    
    // Перегруженный метод для сложения двух дробных чисел
    public double add(double a, double b) {
        return a + b;
    }
}

// Пример переопределения методов (overriding)
class Animal {
    public void makeSound() {
        System.out.println("Животное издает звук");
    }
}

class Dog extends Animal {
    // Переопределение метода родительского класса
    @Override
    public void makeSound() {
        System.out.println("Собака лает: Гав-гав!");
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Пример перегрузки методов ===");
        MathOperations math = new MathOperations();
        System.out.println("math.add(2, 3) = " + math.add(2, 3));
        System.out.println("math.add(2, 3, 4) = " + math.add(2, 3, 4));
        System.out.println("math.add(2.5, 3.7) = " + math.add(2.5, 3.7));
        
        System.out.println("\n=== Пример переопределения методов ===");
        Animal animal = new Animal();
        animal.makeSound();
        
        Dog dog = new Dog();
        dog.makeSound();
        
        // Полиморфизм
        Animal polyDog = new Dog();
        polyDog.makeSound(); // Вызовется переопределенный метод Dog
    }
}