public class StringBuilderMethods {
    public static void main(String[] args) {
        // 1. Конструкторы
        StringBuilder sb1 = new StringBuilder(); // пустой конструктор
        StringBuilder sb2 = new StringBuilder("Hello"); // с начальной строкой
        StringBuilder sb3 = new StringBuilder(50); // с начальной емкостью
        
        System.out.println("1. Исходная строка: " + sb2);
        
        // 2. append() - добавление в конец
        sb2.append(" World");
        System.out.println("2. После append: " + sb2); // Hello World
        
        // 3. insert() - вставка в указанную позицию
        sb2.insert(6, "Java ");
        System.out.println("3. После insert: " + sb2); // Hello Java World
        
        // 4. delete() - удаление части строки
        sb2.delete(0, 6);
        System.out.println("4. После delete: " + sb2); // Java World
        
        // 5. deleteCharAt() - удаление одного символа
        sb2.deleteCharAt(4);
        System.out.println("5. После deleteCharAt: " + sb2); // JavaWorld
        
        // 6. replace() - замена части строки
        sb2.replace(0, 4, "Hi");
        System.out.println("6. После replace: " + sb2); // HiWorld
        
        // 7. reverse() - реверс строки
        sb2.reverse();
        System.out.println("7. После reverse: " + sb2); // dlroWiH
        
        // 8. setCharAt() - изменение одного символа
        sb2.reverse(); // возвращаем обратно
        sb2.setCharAt(2, ' ');
        System.out.println("8. После setCharAt: " + sb2); // Hi World
        
        // 9. substring() - получение подстроки
        String sub = sb2.substring(3);
        System.out.println("9. substring(3): " + sub); // World
        
        // 10. capacity() и length() - емкость и длина
        System.out.println("10. capacity(): " + sb2.capacity() + 
                          ", length(): " + sb2.length());
        
        // 11. ensureCapacity() - гарантированная минимальная емкость
        sb2.ensureCapacity(100);
        System.out.println("11. capacity после ensureCapacity(100): " + sb2.capacity());
        
        // 12. indexOf() - поиск подстроки
        int index = sb2.indexOf("World");
        System.out.println("12. indexOf('World'): " + index);
        
        // 13. charAt() - получение символа по индексу
        char ch = sb2.charAt(0);
        System.out.println("13. charAt(0): " + ch);
    }
}