import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ScannerFileExample {
    public static void main(String[] args) {
        System.out.println("=== Пример чтения данных из текстового файла с помощью Scanner ===\n");
        
        String fileName = "data.txt";
        
        // Создаем тестовый файл с разными типами данных
        createTestFile(fileName);
        
        // Пример 1: Простое чтение по строкам
        System.out.println("1. Чтение файла построчно:");
        try (Scanner scanner = new Scanner(new File(fileName))) {
            int lineNumber = 1;
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                System.out.printf("Строка %d: %s%n", lineNumber++, line);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден: " + e.getMessage());
        }
        
        // Пример 2: Чтение файла по словам (токенам)
        System.out.println("\n2. Чтение файла по словам (используя разделители):");
        try (Scanner scanner = new Scanner(new File(fileName))) {
            // Можно установить свой разделитель, по умолчанию пробел
            scanner.useDelimiter("[\\s.,;!?]+"); // пробелы, точки, запятые и т.д.
            
            int wordCount = 1;
            while (scanner.hasNext()) {
                String word = scanner.next();
                System.out.printf("Слово %d: '%s'%n", wordCount++, word);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден: " + e.getMessage());
        }
        
        // Пример 3: Чтение файла с разными типами данных
        System.out.println("\n3. Чтение файла со смешанными типами данных:");
        try (Scanner scanner = new Scanner(new File(fileName))) {
            System.out.println("Содержимое файла:");
            
            // Пропускаем первые две строки (заголовки)
            if (scanner.hasNextLine()) scanner.nextLine(); // Строка 1
            if (scanner.hasNextLine()) scanner.nextLine(); // Строка 2
            
            // Читаем остальные данные с учетом их типов
            int studentCount = 0;
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (line.isEmpty()) continue; // пропускаем пустые строки
                
                // Создаем сканер для текущей строки
                Scanner lineScanner = new Scanner(line);
                lineScanner.useDelimiter("[,\\s]+"); // разделители: запятая или пробелы
                
                if (lineScanner.hasNext()) {
                    String name = lineScanner.next();
                    if (lineScanner.hasNextInt()) {
                        int age = lineScanner.nextInt();
                        if (lineScanner.hasNextDouble()) {
                            double score = lineScanner.nextDouble();
                            studentCount++;
                            System.out.printf("Студент %d: %s, возраст: %d, средний балл: %.2f%n", 
                                studentCount, name, age, score);
                        }
                    }
                }
                lineScanner.close();
            }
        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден: " + e.getMessage());
        }
        
        // Пример 4: Чтение данных с проверкой типа
        System.out.println("\n4. Чтение с проверкой типа данных:");
        try (Scanner scanner = new Scanner(new File(fileName))) {
            // Пропускаем заголовок
            if (scanner.hasNextLine()) scanner.nextLine();
            
            System.out.println("Поиск чисел в файле:");
            int numberCount = 0;
            
            // Используем hasNextInt(), hasNextDouble() и т.д. для проверки
            while (scanner.hasNext()) {
                if (scanner.hasNextInt()) {
                    int num = scanner.nextInt();
                    numberCount++;
                    System.out.printf("Найдено целое число #%d: %d%n", numberCount, num);
                } else if (scanner.hasNextDouble()) {
                    double num = scanner.nextDouble();
                    numberCount++;
                    System.out.printf("Найдено дробное число #%d: %.2f%n", numberCount, num);
                } else {
                    // Если не число, пропускаем токен
                    scanner.next();
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден: " + e.getMessage());
        }
        
        // Пример 5: Чтение CSV файла
        System.out.println("\n5. Чтение CSV-подобного файла:");
        String csvFileName = "students.csv";
        createCSVFile(csvFileName);
        
        try (Scanner scanner = new Scanner(new File(csvFileName))) {
            // Устанавливаем разделитель для CSV (запятая)
            scanner.useDelimiter(",|\\n");
            
            System.out.println("Данные студентов из CSV:");
            int row = 0;
            while (scanner.hasNext()) {
                String value = scanner.next().trim();
                if (!value.isEmpty()) {
                    System.out.printf("Строка %d, значение: '%s'%n", ++row, value);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден: " + e.getMessage());
        }
        
        // Пример 6: Обработка исключений при чтении
        System.out.println("\n6. Обработка исключений при чтении:");
        try {
            Scanner scanner = new Scanner(new File("несуществующий_файл.txt"));
            while (scanner.hasNextLine()) {
                System.out.println(scanner.nextLine());
            }
            scanner.close();
        } catch (FileNotFoundException e) {
            System.out.println("Ошибка: " + e.getMessage());
            System.out.println("Проверьте путь к файлу и его наличие.");
        }
        
        // Удаляем временные файлы
        deleteFile(fileName);
        deleteFile(csvFileName);
    }
    
    // Метод для создания тестового файла
    private static void createTestFile(String fileName) {
        try (java.io.FileWriter writer = new java.io.FileWriter(fileName)) {
            writer.write("=== Данные студентов ===\n");
            writer.write("Имя, Возраст, Средний балл\n");
            writer.write("Иван, 20, 4.5\n");
            writer.write("Мария, 21, 4.7\n");
            writer.write("Петр, 19, 4.2\n");
            writer.write("Анна, 22, 4.9\n");
            writer.write("\n"); // Пустая строка
            writer.write("Курсы: Java, Алгоритмы, Базы данных\n");
            writer.write("Статистика: 15 студентов, 3 преподавателя\n");
        } catch (java.io.IOException e) {
            System.err.println("Ошибка при создании файла: " + e.getMessage());
        }
    }
    
    // Метод для создания CSV файла
    private static void createCSVFile(String fileName) {
        try (java.io.FileWriter writer = new java.io.FileWriter(fileName)) {
            writer.write("ID,Name,Age,Course,Grade\n");
            writer.write("1,Иван,20,Java,4.5\n");
            writer.write("2,Мария,21,Алгоритмы,4.7\n");
            writer.write("3,Петр,19,Базы данных,4.2\n");
            writer.write("4,Анна,22,Java,4.9\n");
        } catch (java.io.IOException e) {
            System.err.println("Ошибка при создании CSV файла: " + e.getMessage());
        }
    }
    
    // Метод для удаления файла
    private static void deleteFile(String fileName) {
        java.io.File file = new java.io.File(fileName);
        if (file.exists()) {
            file.delete();
        }
    }
}