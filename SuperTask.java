class A {
    String message = "Сообщение из класса A";
    
    public A() {
        System.out.println("Конструктор A");
    }
    
    public A(String text) {
        System.out.println("Конструктор A с параметром: " + text);
    }
    
    public void show() {
        System.out.println("Метод show() в классе A");
    }
    
    public void display() {
        System.out.println("Метод display() в классе A");
    }
}

class B extends A {
    String message = "Сообщение из класса B";
    
    // Вариант 1: Вызов конструктора родительского класса
    public B() {
        super(); // Явный вызов конструктора родительского класса
        System.out.println("Конструктор B");
    }
    
    public B(String text) {
        super(text); // Вызов параметризованного конструктора родителя
        System.out.println("Конструктор B с параметром");
    }
    
    // Вариант 2: Обращение к полю родительского класса
    public void printMessages() {
        System.out.println("Поле B: " + this.message); // Поле текущего класса
        System.out.println("Поле A: " + super.message); // Поле родительского класса
    }
    
    // Вариант 3: Вызов метода родительского класса
    @Override
    public void show() {
        System.out.println("Метод show() в классе B");
        super.show(); // Вызов метода родительского класса
        super.display(); // Вызов другого метода родительского класса
    }
}

public class SuperTask {
    public static void main(String[] args) {
        System.out.println("=== Демонстрация всех вариантов super ===\n");
        
        // Создаем объект B
        B obj1 = new B();
        System.out.println();
        
        // Параметризованный конструктор
        B obj2 = new B("тест");
        System.out.println();
        
        // Обращение к полям родительского и дочернего классов
        obj1.printMessages();
        System.out.println();
        
        // Вызов переопределенного метода с super
        obj1.show();
    }
}