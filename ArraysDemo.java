import java.util.Arrays;
import java.util.Comparator;

public class ArraysDemo {
    public static void main(String[] args) {
        System.out.println("=== Демонстрация методов класса Arrays ===\n");
        
        // Создаем тестовые массивы
        int[] numbers = {5, 2, 8, 1, 9};
        int[] numbers2 = {5, 2, 8, 1, 9};
        int[] numbers3 = {1, 2, 3, 4, 5};
        
        // 1. Метод toString()
        System.out.println("1. Arrays.toString():");
        System.out.println("numbers = " + Arrays.toString(numbers));
        
        // 2. Метод binarySearch()
        System.out.println("\n2. Arrays.binarySearch():");
        
        // Для binarySearch массив должен быть отсортирован
        int[] sortedNumbers = numbers.clone();
        Arrays.sort(sortedNumbers);
        System.out.println("Отсортированный массив: " + Arrays.toString(sortedNumbers));
        
        int index = Arrays.binarySearch(sortedNumbers, 8);
        System.out.println("Индекс элемента 8: " + index);
        
        // Если элемент не найден
        int notFound = Arrays.binarySearch(sortedNumbers, 10);
        System.out.println("Поиск элемента 10: " + notFound + " (отрицательное значение)");
        
        // 3. Метод equals()
        System.out.println("\n3. Arrays.equals():");
        System.out.println("numbers == numbers2: " + (numbers == numbers2)); // false - разные ссылки
        System.out.println("Arrays.equals(numbers, numbers2): " + Arrays.equals(numbers, numbers2)); // true - одинаковые элементы
        System.out.println("Arrays.equals(numbers, numbers3): " + Arrays.equals(numbers, numbers3)); // false - разные элементы
        
        // 4. Метод compare() (появился в Java 9)
        System.out.println("\n4. Arrays.compare():");
        System.out.println("Сравнение numbers и numbers2: " + Arrays.compare(numbers, numbers2)); // 0 - равны
        System.out.println("Сравнение numbers и numbers3: " + Arrays.compare(numbers, numbers3)); // положительное число - numbers > numbers3
        
        // compare() возвращает:
        // - 0 если массивы равны
        // - отрицательное число если первый массив лексикографически меньше
        // - положительное число если первый массив лексикографически больше
        
        // 5. Метод sort()
        System.out.println("\n5. Arrays.sort():");
        int[] unsorted = {7, 3, 9, 1, 4};
        System.out.println("До сортировки: " + Arrays.toString(unsorted));
        
        Arrays.sort(unsorted);
        System.out.println("После сортировки: " + Arrays.toString(unsorted));
        
        // Сортировка с указанием диапазона
        int[] partialArray = {7, 3, 9, 1, 4, 6, 2};
        Arrays.sort(partialArray, 2, 5); // Сортирует элементы с индекса 2 (включительно) до 5 (исключительно)
        System.out.println("Частичная сортировка (индексы 2-5): " + Arrays.toString(partialArray));
        
        // Сортировка с использованием Comparator (для объектов)
        System.out.println("\n6. Дополнительные примеры:");
        
        // Массив строк
        String[] words = {"яблоко", "апельсин", "банан", "виноград"};
        System.out.println("Массив строк до сортировки: " + Arrays.toString(words));
        
        Arrays.sort(words);
        System.out.println("После сортировки (по алфавиту): " + Arrays.toString(words));
        
        // Сортировка в обратном порядке
        Arrays.sort(words, Comparator.reverseOrder());
        System.out.println("После сортировки (обратный порядок): " + Arrays.toString(words));
        
        // 7. Метод copyOf()
        System.out.println("\n7. Arrays.copyOf():");
        int[] original = {1, 2, 3, 4, 5};
        int[] copy = Arrays.copyOf(original, 3); // Копирует первые 3 элемента
        System.out.println("Копия (первые 3 элемента): " + Arrays.toString(copy));
        
        int[] extendedCopy = Arrays.copyOf(original, 7); // Копирует 5 элементов и добавляет 2 нуля
        System.out.println("Расширенная копия (7 элементов): " + Arrays.toString(extendedCopy));
        
        // 8. Метод fill()
        System.out.println("\n8. Arrays.fill():");
        int[] arrayToFill = new int[5];
        Arrays.fill(arrayToFill, 42); // Заполняет весь массив значением 42
        System.out.println("Массив после fill(42): " + Arrays.toString(arrayToFill));
        
        // Заполнение части массива
        int[] partialFill = new int[5];
        Arrays.fill(partialFill, 1, 4, 7); // Заполняет элементы с 1 по 3 (индекс 4 исключен) значением 7
        System.out.println("Частичное заполнение: " + Arrays.toString(partialFill));
        
        // 9. Многомерные массивы и deepToString()
        System.out.println("\n9. Многомерные массивы:");
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        System.out.println("Двумерный массив (toString): " + Arrays.toString(matrix)); // Неправильно для многомерных
        
        System.out.println("Двумерный массив (deepToString): " + Arrays.deepToString(matrix)); // Правильно
        
        // Сравнение многомерных массивов
        int[][] matrix2 = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        System.out.println("Сравнение многомерных массивов (equals): " + Arrays.equals(matrix, matrix2)); // false
        System.out.println("Сравнение многомерных массивов (deepEquals): " + Arrays.deepEquals(matrix, matrix2)); // true
    }
}
