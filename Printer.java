public class Printer {
    
    // Метод 1: Печать строк
    public void print(String... strings) {
        System.out.println("Печатаю строки:");
        for (String s : strings) {
            System.out.println("- " + s);
        }
    }
    
    // Метод 2: Печать чисел
    public void print(int... numbers) {
        System.out.println("Печатаю целые числа:");
        for (int n : numbers) {
            System.out.println("- " + n);
        }
    }
    
    // Метод 3: Печать чисел с указанием типа
    public void print(String message, int... numbers) {
        System.out.println(message);
        for (int n : numbers) {
            System.out.println("- " + n);
        }
    }
    
    public static void main(String[] args) {
        Printer printer = new Printer();
        
        printer.print("Hello", "World", "Java");        // String...
        printer.print(1, 2, 3, 4, 5);                   // int...
        printer.print("Числа для расчета:", 10, 20, 30); // String, int...
    }
}