// Объявляем класс как final
final class FinalClass {
    public void show() {
        System.out.println("Это финальный класс");
    }
}

// Попытка наследования final-класса приведет к ошибке компиляции
class ExtendedClass extends FinalClass {
    // Ошибка: нельзя наследовать от финального класса
}

// Вместо этого можно использовать композицию
class CompositionExample {
    private FinalClass finalClass = new FinalClass();
    
    public void useFinalClass() {
        finalClass.show();
    }
}

public class FinalClass {
    public static void main(String[] args) {
        FinalClass obj = new FinalClass();
        obj.show();
        
        CompositionExample comp = new CompositionExample();
        comp.useFinalClass(); // Используем композицию вместо наследования
    }
}