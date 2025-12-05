/**
 * Класс Calculator предоставляет базовые математические операции.
 * 
 * Этот класс демонстрирует правильное использование JavaDoc комментариев.
 * JavaDoc позволяет автоматически генерировать документацию из исходного кода.
 * 
 * @author Александр
 * @version 1.0
 * @since 1.0
 */
public class Calculator {
    
    /**
     * Складывает два числа.
     * 
     * @param a первое число
     * @param b второе число
     * @return сумма a и b
     * 
     * @example
     * int result = Calculator.add(5, 3);  // result = 8
     */
    public static int add(int a, int b) {
        return a + b;
    }
    
    /**
     * Вычитает второе число из первого.
     * 
     * @param a уменьшаемое
     * @param b вычитаемое
     * @return разность a - b
     * 
     * @throws IllegalArgumentException если результат меньше 0
     */
    public static int subtract(int a, int b) {
        int result = a - b;
        if (result < 0) {
            throw new IllegalArgumentException("Результат не может быть отрицательным");
        }
        return result;
    }
    
    /**
     * Умножает два числа.
     * 
     * @param a первый множитель
     * @param b второй множитель
     * @return произведение a * b
     * 
     * @see #divide(int, int) для деления чисел
     */
    public static int multiply(int a, int b) {
        return a * b;
    }
    
    /**
     * Делит первое число на второе.
     * 
     * @param a делимое
     * @param b делитель
     * @return результат деления a / b
     * 
     * @throws ArithmeticException если b равно нулю
     * @throws IllegalArgumentException если b меньше или равен нулю
     * 
     * @deprecated Используйте {@link #divideWithRemainder(int, int)} вместо этого
     */
    @Deprecated(since = "1.1", forRemoval = true)
    public static int divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Деление на ноль!");
        }
        return a / b;
    }
    
    /**
     * Делит первое число на второе и возвращает результат с остатком.
     * 
     * <p>Этот метод является улучшенной версией {@link #divide(int, int)}.</p>
     * 
     * @param a делимое (положительное число)
     * @param b делитель (положительное число, не равное нулю)
     * @return результат деления в формате "частное остаток"
     * 
     * @throws IllegalArgumentException если b <= 0
     * 
     * @example
     * String result = Calculator.divideWithRemainder(17, 5);
     * // result = "3 остаток 2"
     * 
     * @since 1.1
     */
    public static String divideWithRemainder(int a, int b) {
        if (b <= 0) {
            throw new IllegalArgumentException("Делитель должен быть положительным числом!");
        }
        int quotient = a / b;
        int remainder = a % b;
        return quotient + " остаток " + remainder;
    }
    
    /**
     * Главный метод для демонстрации работы класса.
     * 
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        System.out.println("Сложение: 10 + 5 = " + add(10, 5));
        System.out.println("Вычитание: 10 - 3 = " + subtract(10, 3));
        System.out.println("Умножение: 7 * 6 = " + multiply(7, 6));
        System.out.println("Деление с остатком: 17 / 5 = " + divideWithRemainder(17, 5));
    }
}
