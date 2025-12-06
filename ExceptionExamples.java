public class ExceptionExamples {
    public static void main(String[] args) {
        System.out.println("=== Примеры исключений в Java ===\n");
        
        // 1. ArithmeticException - арифметическая ошибка (деление на 0)
        System.out.println("1. ArithmeticException (деление на ноль):");
        try {
            int result = 10 / 0; // Деление на ноль
            System.out.println("Результат: " + result);
        } catch (ArithmeticException e) {
            System.out.println("   Поймано исключение: " + e.getClass().getSimpleName());
            System.out.println("   Сообщение: " + e.getMessage());
        }
        
        // 2. ArrayIndexOutOfBoundsException - выход за границы массива
        System.out.println("\n2. ArrayIndexOutOfBoundsException:");
        try {
            int[] numbers = {1, 2, 3};
            System.out.println("   Пытаемся получить элемент numbers[5]: " + numbers[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("   Поймано исключение: " + e.getClass().getSimpleName());
            System.out.println("   Неверный индекс: " + e.getMessage());
        }
        
        // 3. IllegalArgumentException - неверный аргумент метода
        System.out.println("\n3. IllegalArgumentException:");
        try {
            setAge(-5); // Вызываем метод с недопустимым аргументом
        } catch (IllegalArgumentException e) {
            System.out.println("   Поймано исключение: " + e.getClass().getSimpleName());
            System.out.println("   Сообщение: " + e.getMessage());
        }
        
        // 4. ClassCastException - ошибка приведения типов
        System.out.println("\n4. ClassCastException:");
        try {
            Object obj = "Это строка";
            Integer number = (Integer) obj; // Неправильное приведение типа
            System.out.println("   Число: " + number);
        } catch (ClassCastException e) {
            System.out.println("   Поймано исключение: " + e.getClass().getSimpleName());
            System.out.println("   Невозможно привести тип: " + e.getMessage());
        }
        
        // 5. NullPointerException - обращение к null
        System.out.println("\n5. NullPointerException:");
        try {
            String text = null;
            System.out.println("   Длина строки: " + text.length()); // text = null!
        } catch (NullPointerException e) {
            System.out.println("   Поймано исключение: " + e.getClass().getSimpleName());
            System.out.println("   Сообщение: " + e.getMessage());
        }
        
        // 6. Пример с цепочкой исключений
        System.out.println("\n6. Цепочка исключений и finally:");
        try {
            String[] array = {"один", "два", "три"};
            System.out.println("   Четвертый элемент: " + array[3]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("   Ошибка: выход за границы массива");
            throw new RuntimeException("Дополнительная информация", e); // Создание цепочки
        } finally {
            System.out.println("   Блок finally выполняется ВСЕГДА");
        }
    }
    
    // Метод, который выбрасывает IllegalArgumentException
    private static void setAge(int age) {
        if (age < 0 || age > 150) {
            throw new IllegalArgumentException("Возраст должен быть от 0 до 150. Передано: " + age);
        }
        System.out.println("   Возраст установлен: " + age);
    }
}