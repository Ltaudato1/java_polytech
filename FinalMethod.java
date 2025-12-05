class Parent {
    // Объявляем метод как final
    public final void display() {
        System.out.println("Это финальный метод в родительском классе");
    }
}

class Child extends Parent {
    // Попытка переопределить final-метод приведет к ошибке компиляции
    @Override
    public void display() {
        System.out.println("Попытка переопределить final-метод");
    }
}

public class FinalMethod {
    public static void main(String[] args) {
        Parent parent = new Parent();
        parent.display(); // Корректно
        
        Child child = new Child();
        child.display();
        
        // Вывод: нельзя переопределить final-метод
    }
}