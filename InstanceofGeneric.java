import java.util.*;

public class InstanceofGeneric {
    public static void main(String[] args) {
        System.out.println("=== Instanceof с параметризованными классами ===\n");
        
        // 1. Базовые примеры с коллекциями
        List<String> stringList = new ArrayList<>();
        List<Integer> integerList = new ArrayList<>();
        
        System.out.println("1. Проверка параметризованных коллекций:");
        System.out.println("stringList instanceof List: " + (stringList instanceof List));
        System.out.println("stringList instanceof ArrayList: " + (stringList instanceof ArrayList));
        System.out.println("stringList instanceof Collection: " + (stringList instanceof Collection));
        
        // 2. Instanceof с generic типами - ВАЖНО: из-за стирания типов
        System.out.println("\n2. Ограничения instanceof из-за стирания типов:");
        System.out.println("НЕЛЬЗЯ проверить: stringList instanceof List<String>");
        System.out.println("НЕЛЬЗЯ проверить: stringList instanceof ArrayList<String>");
        
        // 3. Пример с собственными параметризованными классами
        System.out.println("\n3. Собственные параметризованные классы:");
        
        Box<String> stringBox = new Box<>("Hello");
        Box<Integer> integerBox = new Box<>(123);
        Box<Double> doubleBox = new Box<>(45.67);
        
        System.out.println("stringBox instanceof Box: " + (stringBox instanceof Box));
        System.out.println("integerBox instanceof Box: " + (integerBox instanceof Box));
        System.out.println("stringBox instanceof Object: " + (stringBox instanceof Object));
        
        // 4. Проверка содержимого с помощью instanceof
        System.out.println("\n4. Проверка содержимого через get():");
        System.out.println("stringBox.get() instanceof String: " + (stringBox.get() instanceof String));
        System.out.println("integerBox.get() instanceof Integer: " + (integerBox.get() instanceof Integer));
        System.out.println("integerBox.get() instanceof Number: " + (integerBox.get() instanceof Number));
        
        // 5. Generic классы с ограничениями (bounds)
        System.out.println("\n5. Generic классы с ограничениями:");
        
        NumberBox<Integer> intNumberBox = new NumberBox<>(100);
        NumberBox<Double> doubleNumberBox = new NumberBox<>(3.14);
        
        System.out.println("intNumberBox instanceof NumberBox: " + (intNumberBox instanceof NumberBox));
        System.out.println("intNumberBox.get() instanceof Integer: " + (intNumberBox.get() instanceof Integer));
        System.out.println("intNumberBox.get() instanceof Number: " + (intNumberBox.get() instanceof Number));
        System.out.println("doubleNumberBox.get() instanceof Double: " + (doubleNumberBox.get() instanceof Double));
        
        // 6. Работа с wildcard типами
        System.out.println("\n6. Instanceof с wildcard типами:");
        
        List<? extends Number> numbers = Arrays.asList(1, 2, 3);
        List<? super Integer> integers = new ArrayList<Number>();
        
        System.out.println("numbers instanceof List: " + (numbers instanceof List));
        System.out.println("integers instanceof List: " + (integers instanceof List));
        
        System.out.println("\n7. Обработка разных типов:");
        
        processObject(stringBox);
        processObject(integerBox);
        processObject(doubleBox);
        processObject("Простая строка");
        processObject(42);
        
        // 8. Особый случай: массивы с generic типами
        System.out.println("\n8. Массивы generic типов:");
        Box<String>[] boxes = new Box[3]; // Создание массива raw типа
        boxes[0] = new Box<>("test");
        
        System.out.println("boxes instanceof Box[]: " + (boxes instanceof Box[]));
        System.out.println("boxes[0] instanceof Box: " + (boxes[0] instanceof Box));
    }
    
    // Метод для обработки объектов разных типов
    public static void processObject(Object obj) {
        if (obj instanceof Box) {
            Box<?> box = (Box<?>) obj;
            System.out.println("Это Box, содержимое: " + box.get() + 
                             ", тип содержимого: " + (box.get() != null ? box.get().getClass().getSimpleName() : "null"));
        } else if (obj instanceof String) {
            System.out.println("Это String: " + obj);
        } else if (obj instanceof Integer) {
            System.out.println("Это Integer: " + obj);
        } else {
            System.out.println("Неизвестный тип: " + obj.getClass().getSimpleName());
        }
    }
}

// Простой generic класс
class Box<T> {
    private T content;
    
    public Box(T content) {
        this.content = content;
    }
    
    public T get() {
        return content;
    }
    
    public void set(T content) {
        this.content = content;
    }
}

// Generic класс с ограничением extends
class NumberBox<T extends Number> {
    private T number;
    
    public NumberBox(T number) {
        this.number = number;
    }
    
    public T get() {
        return number;
    }
    
    public double doubleValue() {
        return number.doubleValue();
    }
}

// Generic класс с несколькими ограничениями
interface SoundMaker {
    void makeSound();
}

interface Movable {
    void move();
}

class AnimalBox<T extends Animal & SoundMaker & Movable> {
    private T animal;
    
    public AnimalBox(T animal) {
        this.animal = animal;
    }
    
    public void performActions() {
        animal.makeSound();
        animal.move();
    }
    
    public boolean isAnimal(Object obj) {
        return obj instanceof Animal;
    }
}

// Базовые классы для демонстрации
class Animal {}
class Dog extends Animal implements SoundMaker, Movable {
    public void makeSound() {
        System.out.println("Гав!");
    }
    public void move() {
        System.out.println("Собака бежит");
    }
}