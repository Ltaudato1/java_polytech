import java.util.Objects;

public class Person {
    private String name;
    private int age;
    private String passportNumber;
    
    public Person(String name, int age, String passportNumber) {
        this.name = name;
        this.age = age;
        this.passportNumber = passportNumber;
    }
    
    // Переопределение метода equals()
    @Override
    public boolean equals(Object obj) {
        // 1. Проверка рефлексивности: объект равен самому себе
        if (this == obj) {
            return true;
        }
        
        // 2. Проверка на null и совместимость типов
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        
        // 3. Приведение типа
        Person other = (Person) obj;
        
        // 4. Сравнение значимых полей
        // Важно: сравнение полей должно быть симметричным и транзитивным
        return age == other.age &&
               Objects.equals(name, other.name) &&
               Objects.equals(passportNumber, other.passportNumber);
    }
    
    // Переопределение hashCode() в соответствии с equals()
    @Override
    public int hashCode() {
        // Используем те же поля, что и в equals()
        return Objects.hash(name, age, passportNumber);
    }
    
    // Переопределение toString() для удобного вывода
    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age + 
               ", passportNumber='" + passportNumber + "'}";
    }
    
    public static void main(String[] args) {
        // Тестирование equals()
        Person person1 = new Person("Иван", 30, "AB123456");
        Person person2 = new Person("Иван", 30, "AB123456");
        Person person3 = new Person("Мария", 25, "CD789012");
        Person person4 = new Person("Иван", 30, "EF345678");
        
        System.out.println("=== Тестирование метода equals() ===\n");
        
        // Рефлексивность
        System.out.println("1. Рефлексивность:");
        System.out.println("person1.equals(person1) = " + person1.equals(person1)); // true
        
        // Симметричность
        System.out.println("\n2. Симметричность:");
        System.out.println("person1.equals(person2) = " + person1.equals(person2)); // true
        System.out.println("person2.equals(person1) = " + person2.equals(person1)); // true
        
        // Транзитивность
        Person person5 = new Person("Иван", 30, "AB123456");
        System.out.println("\n3. Транзитивность:");
        System.out.println("person1.equals(person2) = " + person1.equals(person2)); // true
        System.out.println("person2.equals(person5) = " + person2.equals(person5)); // true
        System.out.println("person1.equals(person5) = " + person1.equals(person5)); // true
        
        // Сравнение с null
        System.out.println("\n4. Сравнение с null:");
        System.out.println("person1.equals(null) = " + person1.equals(null)); // false
        
        // Разные объекты
        System.out.println("\n5. Разные объекты:");
        System.out.println("person1.equals(person3) = " + person1.equals(person3)); // false
        System.out.println("person1.equals(person4) = " + person1.equals(person4)); // false (разные паспорта)
        
        // Согласованность
        System.out.println("\n6. Согласованность (многократный вызов):");
        for (int i = 0; i < 3; i++) {
            System.out.println("Вызов " + (i + 1) + ": person1.equals(person2) = " + 
                             person1.equals(person2)); // всегда true
        }
        
        // Проверка hashCode()
        System.out.println("\n=== Проверка hashCode() ===");
        System.out.println("person1.hashCode() = " + person1.hashCode());
        System.out.println("person2.hashCode() = " + person2.hashCode());
        System.out.println("Хэш-коды равны: " + (person1.hashCode() == person2.hashCode())); // true
        
        // Пример с использованием в коллекциях
        System.out.println("\n=== Использование в HashSet ===");
        java.util.HashSet<Person> set = new java.util.HashSet<>();
        set.add(person1);
        set.add(person2); // Дубликат - не добавится
        set.add(person3);
        System.out.println("Размер HashSet: " + set.size()); // 2 (person1/person2 считаются одинаковыми)
    }
}