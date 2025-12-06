public class ExceptionExample {
    
    public static void main(String[] args) {
        System.out.println("=== Начало работы программы ===\n");
        
        // Первое исключение - БУДЕТ ПЕРЕХВАЧЕНО И ОБРАБОТАНО
        System.out.println("1. Демонстрация перехваченного исключения:");
        try {
            divideNumbers(10, 0); // Вызов метода с делением на 0
        } catch (ArithmeticException e) {
            System.out.println("   Исключение ПЕРЕХВАЧЕНО: " + e.getMessage());
            System.out.println("   Программа продолжает работу...\n");
        }
        
        // Второе исключение - НЕ БУДЕТ ПЕРЕХВАЧЕНО, приведет к аварийной остановке
        System.out.println("2. Демонстрация неперехваченного исключения:");
        
        // Здесь возникает исключение, но нет try-catch для его обработки
        accessInvalidArrayIndex(); // Этот метод вызовет исключение
        
        // Этот код НЕ выполнится, так как предыдущий вызов приведет к аварийной остановке
        System.out.println("   Этот текст никогда не будет выведен");
    }
    
    // Метод, который может выбросить ArithmeticException (деление на ноль)
    public static void divideNumbers(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Деление на ноль недопустимо!");
        }
        int result = a / b;
        System.out.println("   Результат деления: " + result);
    }
    
    // Метод, который выбросит ArrayIndexOutOfBoundsException
    // и НЕ обработает его (нет try-catch)
    public static void accessInvalidArrayIndex() {
        int[] numbers = {1, 2, 3};
        
        System.out.println("   Пытаемся получить элемент массива с индексом 5...");
        
        // Здесь возникает исключение, но в этом методе нет обработчика
        int value = numbers[5]; // Неправильный индекс!
        
        System.out.println("   Значение: " + value); // Этот код не выполнится
    }
}