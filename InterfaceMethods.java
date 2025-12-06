// ===== Практика #1: Интерфейс с default и static методами =====

interface PaymentSystem {
    // Абстрактный метод (обязателен для реализации)
    void processPayment(double amount);
    
    // Default метод (не обязателен для переопределения)
    default String getPaymentDetails() {
        return "Платеж обработан через общую систему";
    }
    
    // Static метод (вызывается через интерфейс)
    static String getSystemVersion() {
        return "Payment System v2.0";
    }
    
    // Еще один default метод для демонстрации
    default void showStatus() {
        System.out.println("Статус платежа: в обработке");
    }
}

// Класс, реализующий интерфейс
class CreditCardPayment implements PaymentSystem {
    private String cardNumber;
    
    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }
    
    // Обязательная реализация абстрактного метода
    @Override
    public void processPayment(double amount) {
        System.out.printf("Обработка платежа на сумму %.2f с карты %s%n", 
                         amount, maskCardNumber(cardNumber));
    }
    
    // Переопределение default метода (не обязательно)
    @Override
    public String getPaymentDetails() {
        return "Платеж обработан через кредитную карту: " + maskCardNumber(cardNumber);
    }
    
    private String maskCardNumber(String cardNumber) {
        if (cardNumber.length() > 4) {
            return "****-****-****-" + cardNumber.substring(cardNumber.length() - 4);
        }
        return cardNumber;
    }
}

// Другой класс, реализующий интерфейс без переопределения default метода
class PayPalPayment implements PaymentSystem {
    private String email;
    
    public PayPalPayment(String email) {
        this.email = email;
    }
    
    @Override
    public void processPayment(double amount) {
        System.out.printf("Обработка платежа на сумму %.2f через PayPal: %s%n", 
                         amount, email);
    }
}

// ===== Практика #2: Конфликт интерфейсов с одинаковыми default методами =====

interface Printer {
    default void print() {
        System.out.println("Печать из интерфейса Printer");
    }
    
    // Абстрактный метод
    void setup();
}

interface Scanner {
    default void print() {
        System.out.println("Сканирование и печать из интерфейса Scanner");
    }
    
    void scan();
}

// Класс, реализующий оба интерфейса - будет ошибка компиляции из-за конфликта default методов
// Необходимо явно переопределить конфликтующий метод

class MultiFunctionDevice implements Printer, Scanner {
    // Обязаны переопределить конфликтующий default метод
    @Override
    public void print() {
        // Можем выбрать одну из реализаций или создать свою
        Printer.super.print(); // Явно вызываем метод из Printer
        // Или Scanner.super.print();
        // Или полностью свою реализацию
        
        System.out.println("Печать из MultiFunctionDevice (объединенная реализация)");
    }
    
    // Реализация абстрактных методов
    @Override
    public void setup() {
        System.out.println("Настройка устройства");
    }
    
    @Override
    public void scan() {
        System.out.println("Сканирование документа");
    }
}

// Альтернатива: если мы хотим использовать одну из реализаций по умолчанию
class SimplePrinter implements Printer, Scanner {
    // Решаем конфликт, явно указывая использовать метод из Printer
    @Override
    public void print() {
        Printer.super.print(); // Явный вызов реализации из Printer
    }
    
    @Override
    public void setup() {
        System.out.println("Простая настройка принтера");
    }
    
    @Override
    public void scan() {
        System.out.println("Базовое сканирование");
    }
}

// ===== Демонстрация =====

public class InterfaceMethods {
    public static void main(String[] args) {
        System.out.println("=== Практика #1: Default и static методы в интерфейсах ===\n");
        
        // Способ 1: Через объект класса, реализующего интерфейс
        PaymentSystem creditCard = new CreditCardPayment("1234567812345678");
        creditCard.processPayment(100.50);
        System.out.println(creditCard.getPaymentDetails()); // Вызов переопределенного default метода
        creditCard.showStatus(); // Вызов default метода без переопределения
        
        System.out.println();
        
        PaymentSystem paypal = new PayPalPayment("user@example.com");
        paypal.processPayment(75.25);
        System.out.println(paypal.getPaymentDetails()); // Вызов default метода из интерфейса
        paypal.showStatus();
        
        // Способ 2: Вызов static метода через интерфейс
        System.out.println("\nСтатический метод интерфейса:");
        System.out.println(PaymentSystem.getSystemVersion());
        
        // Способ 3: Использование интерфейса как типа
        PaymentSystem[] payments = {creditCard, paypal};
        for (PaymentSystem p : payments) {
            p.processPayment(10.00); // Полиморфный вызов
        }
        
        System.out.println("\n=== Практика #2: Конфликт default методов ===\n");
        
        MultiFunctionDevice mfd = new MultiFunctionDevice();
        mfd.setup();
        mfd.scan();
        mfd.print(); // Вызов переопределенного метода
        
        System.out.println();
        
        SimplePrinter simple = new SimplePrinter();
        simple.setup();
        simple.scan();
        simple.print(); // Использует реализацию из Printer
        
        System.out.println("\n=== Разрешение конфликтов ===");
        System.out.println("При конфликте default методов необходимо:");
        System.out.println("1. Явно переопределить метод в классе");
        System.out.println("2. Выбрать одну из реализаций: Интерфейс.super.метод()");
        System.out.println("3. Или предоставить свою собственную реализацию");
        
        // Демонстрация с интерфейсами без конфликта
        System.out.println("\n=== Интерфейс с несколькими default методами без конфликта ===");
        
        AdvancedPrinter advPrinter = new AdvancedPrinter();
        advPrinter.print(); // Из Printable
        advPrinter.showInfo(); // Из Showable
        advPrinter.defaultMethod(); // Из Printable (переопределен)
    }
}

// Дополнительный пример: интерфейсы без конфликта
interface Printable {
    default void print() {
        System.out.println("Печать из Printable");
    }
    
    default void defaultMethod() {
        System.out.println("Default метод Printable");
    }
}

interface Showable {
    default void showInfo() {
        System.out.println("Информация из Showable");
    }
}

// Нет конфликта, так как default методы имеют разные имена
class AdvancedPrinter implements Printable, Showable {
    // Можно переопределить любой default метод при желании
    @Override
    public void defaultMethod() {
        System.out.println("Переопределенный default метод в AdvancedPrinter");
        Printable.super.defaultMethod(); // Можно вызвать оригинальный
    }
}