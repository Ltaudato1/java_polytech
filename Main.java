public class Main {
    public static void main(String[] args) {
        System.out.println("=== Практика #1: Бесконечные циклы ===\n");
        
        // 1. Бесконечный цикл while
        System.out.println("1. Бесконечный цикл while:");
        int counter1 = 0;
        while (true) {
            counter1++;
            System.out.println("Итерация " + counter1);
        }
        
        // 2. Бесконечный цикл do-while
        System.out.println("\n2. Бесконечный цикл do-while:");
        int counter2 = 0;
        do {
            counter2++;
            System.out.println("Итерация " + counter2);
        } while (1 == 1);
        
        System.out.println("\n=== Практика #2: Операторы break и continue ===\n");
        
        // Пример с break и continue в цикле for
        System.out.println("Пример с циклом for (ищем первое чётное число, пропускаем числа кратные 3):");
        
        for (int i = 1; i <= 10; i++) {
            // Пропускаем числа кратные 2
            if (i % 2 == 0) {
                System.out.println("Пропускаем число " + i + " (кратно 2)");
                continue;
            }
            
            // Проверяем на кратность 3
            if (i % 3 == 0) {
                System.out.println("Найдено первое число кратное 3: " + i);
                System.out.println("Прерываем цикл с помощью break");
                break;
            }
            
            System.out.println("Текущее число: " + i + " (нечётное)");
        }
    }
}
