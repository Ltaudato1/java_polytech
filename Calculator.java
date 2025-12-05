public class Calculator {
    
    // Метод 1: Сумма целых чисел
    public int sum(int... numbers) {
        int result = 0;
        for (int n : numbers) {
            result += n;
        }
        System.out.println("Сумма целых чисел: " + result);
        return result;
    }
    
    // Метод 2: Сумма дробных чисел
    public double sum(double... numbers) {
        double result = 0;
        for (double n : numbers) {
            result += n;
        }
        System.out.println("Сумма дробных чисел: " + result);
        return result;
    }
    
    // Метод 3: Объединение строк
    public String concat(String... strings) {
        StringBuilder result = new StringBuilder();
        for (String s : strings) {
            result.append(s);
        }
        System.out.println("Объединенная строка: " + result);
        return result.toString();
    }
    
    // Метод 4: Объединение строк с разделителем (используем char для избежания неоднозначности)
    public String concat(char delimiter, String... strings) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < strings.length; i++) {
            result.append(strings[i]);
            if (i < strings.length - 1) {
                result.append(delimiter);
            }
        }
        System.out.println("Объединенная строка с разделителем '" + delimiter + "': " + result);
        return result.toString();
    }
    
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        
        // Вызов разных перегруженных методов
        calc.sum(1, 2, 3, 4);                       // int...
        calc.sum(1.1, 2.2, 3.3);                    // double...
        calc.concat("Hello", " ", "World", "!");    // String...
        calc.concat(',', "Apple", "Banana", "Orange"); // char, String...
    }
}