import java.util.*;

public class ExtendsSuper {
    public static void main(String[] args) {
        System.out.println("=== Wildcards: <? extends T> и <? super T> ===\n");
        
        // 1. Подготовка данных
        List<Number> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(2.5);
        numbers.add(3L);
        
        List<Integer> integers = Arrays.asList(1, 2, 3, 4, 5);
        List<Double> doubles = Arrays.asList(1.1, 2.2, 3.3);
        
        List<Object> objects = new ArrayList<>();
        objects.add("строка");
        objects.add(123);
        objects.add(new Date());
        
        // 2. <? extends Number> - продюсер (producer), только чтение
        System.out.println("1. <? extends Number> - ТОЛЬКО ЧТЕНИЕ (Producer):\n");
        
        System.out.println("Метод sumElements(integers):");
        System.out.println("Сумма целых чисел: " + sumElements(integers));
        
        System.out.println("\nМетод sumElements(doubles):");
        System.out.println("Сумма дробных чисел: " + sumElements(doubles));
        
        System.out.println("\nМетод printAllNumbers(integers):");
        printAllNumbers(integers);
        
        System.out.println("\nМетод printAllNumbers(doubles):");
        printAllNumbers(doubles);
        
        // 3. <? super Integer> - потребитель (consumer), только запись (и чтение как Object)
        System.out.println("\n\n2. <? super Integer> - ТОЛЬКО ЗАПИСЬ (Consumer):\n");
        
        System.out.println("До добавления в numbers: " + numbers);
        addIntegers(numbers, 10, 20, 30);
        System.out.println("После добавления в numbers: " + numbers);
        
        System.out.println("\nДо добавления в objects: " + objects);
        addIntegers(objects, 100, 200);
        System.out.println("После добавления в objects: " + objects);
        
        // 4. PECS (Producer Extends, Consumer Super) принцип
        System.out.println("\n\n3. PECS принцип:\n");
        
        // Producer - источник данных (extends)
        List<Integer> source = Arrays.asList(1, 2, 3);
        List<Number> destination = new ArrayList<>();
        
        copyElements(source, destination);
        System.out.println("После копирования из source в destination: " + destination);
        
        // 5. Сравнение возможностей
        System.out.println("\n\n4. Сравнение возможностей:\n");
        
        List<? extends Number> producerList = integers;
        List<? super Integer> consumerList = numbers;
        
        // Что можно с <? extends Number>:
        System.out.println("<? extends Number> МОЖНО:");
        System.out.println("  - Читать как Number: Number n = producerList.get(0)");
        System.out.println("  - Итерировать");
        System.out.println("  - Проверять размер");
        
        // Что НЕЛЬЗЯ с <? extends Number>:
        System.out.println("\n<? extends Number> НЕЛЬЗЯ:");
        System.out.println("  - Добавлять элементы (кроме null)");
        // producerList.add(5); // Ошибка компиляции
        
        // Что можно с <? super Integer>:
        System.out.println("\n<? super Integer> МОЖНО:");
        System.out.println("  - Добавлять Integer и его подтипы");
        System.out.println("  - Читать как Object: Object obj = consumerList.get(0)");
        
        // Что НЕЛЬЗЯ с <? super Integer>:
        System.out.println("\n<? super Integer> НЕЛЬЗЯ:");
        System.out.println("  - Читать как конкретный тип (только как Object)");
        
        // 6. Реальный пример из Collections API
        System.out.println("\n\n5. Реальные примеры из Java Collections:\n");
        
        // Collections.copy() использует <? super T> и <? extends T>
        List<Number> dest = new ArrayList<>(Arrays.asList(0, 0, 0, 0, 0));
        Collections.copy(dest, integers);
        System.out.println("После Collections.copy(dest, integers): " + dest);
        
        // Collections.sort() использует <? super T>
        List<Integer> toSort = new ArrayList<>(Arrays.asList(5, 2, 8, 1, 9));
        Collections.sort(toSort);
        System.out.println("После Collections.sort(toSort): " + toSort);
        
        // 7. Wildcards в возвращаемых типах
        System.out.println("\n\n6. Wildcards в возвращаемых типах:\n");
        
        List<? extends Number> result = getNumbers(true);
        System.out.println("getNumbers(true) вернул список с типом: " + 
                          (result.isEmpty() ? "пустой" : result.get(0).getClass().getSimpleName()));
    }
    
    // ========== МЕТОДЫ С <? EXTENDS NUMBER> ==========
    
    // Метод принимает список любых Number и его подклассов
    public static double sumElements(List<? extends Number> numbers) {
        double sum = 0;
        for (Number n : numbers) {
            sum += n.doubleValue();
        }
        return sum;
    }
    
    // Еще один пример с extends
    public static void printAllNumbers(List<? extends Number> numbers) {
        for (Number n : numbers) {
            System.out.println("Число: " + n + " (тип: " + n.getClass().getSimpleName() + ")");
        }
    }
    
    // ========== МЕТОДЫ С <? SUPER INTEGER> ==========
    
    // Метод принимает список, который может хранить Integer и его супертипы
    public static void addIntegers(List<? super Integer> list, Integer... values) {
        for (Integer value : values) {
            list.add(value); // Можно добавлять Integer
            // list.add(new Object()); // Ошибка - нельзя добавлять Object
        }
    }
    
    // Пример метода, который читает из Consumer (только как Object)
    public static void processConsumer(List<? super Integer> list) {
        // Чтение возможно только как Object
        for (Object obj : list) {
            System.out.println("Объект: " + obj);
        }
        
        // Добавление Integer разрешено
        list.add(42);
    }
    
    // ========== PECS ПРИНЦИП ==========
    
    // Копирование из Producer в Consumer
    public static <T> void copyElements(List<? extends T> source, 
                                        List<? super T> destination) {
        for (T element : source) {
            destination.add(element);
        }
    }
    
    // ========== Wildcards в возвращаемых типах ==========
    
    // Метод возвращает List<? extends Number>
    public static List<? extends Number> getNumbers(boolean useIntegers) {
        if (useIntegers) {
            return Arrays.asList(1, 2, 3);
        } else {
            return Arrays.asList(1.1, 2.2, 3.3);
        }
    }
    
    // ========== ДОПОЛНИТЕЛЬНЫЕ ПРИМЕРЫ ==========
    
    // Класс с wildcard в поле
    static class Storage<T> {
        private List<? extends T> items;
        
        public Storage(List<? extends T> items) {
            this.items = items;
        }
        
        public T getFirst() {
            return items.isEmpty() ? null : items.get(0);
        }
    }
    
    // Wildcard с несколькими bounds
    public static <T extends Number & Comparable<T>> T max(List<? extends T> list) {
        if (list.isEmpty()) return null;
        T max = list.get(0);
        for (T item : list) {
            if (item.compareTo(max) > 0) {
                max = item;
            }
        }
        return max;
    }
}