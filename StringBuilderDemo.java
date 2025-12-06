public class StringBuilderDemo {
    public static void main(String[] args) {
        // 1. Создание StringBuilder и добавление строк
        StringBuilder sb = new StringBuilder("Hello");
        sb.append(" World");
        System.out.println("1. После append: " + sb); // Hello World
        
        // 2. Вставка в середину строки
        sb.insert(6, "Java ");
        System.out.println("2. После insert: " + sb); // Hello Java World
        
        // 3. Замена части строки
        sb.replace(0, 5, "Hi");
        System.out.println("3. После replace: " + sb); // Hi Java World
        
        // 4. Удаление части строки
        sb.delete(3, 8);
        System.out.println("4. После delete: " + sb); // Hi World
        
        // 5. Реверс строки
        sb.reverse();
        System.out.println("5. После reverse: " + sb); // dlroW iH
        
        // 6. Возврат к обычной строке
        String result = sb.toString();
        System.out.println("6. toString(): " + result);
    }
}