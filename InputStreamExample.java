import java.io.FileInputStream;
import java.io.InputStream;
import java.io.IOException;

public class InputStreamExample {
    public static void main(String[] args) {
        // Создаем файл с данными для чтения
        createTestFile();
        
        System.out.println("=== Демонстрация метода read() класса InputStream ===\n");
        
        // 1. Использование read() - читает один байт
        System.out.println("1. Чтение файла по одному байту:");
        try (InputStream inputStream = new FileInputStream("test_data.txt")) {
            int byteData;
            int counter = 0;
            
            // read() возвращает -1 при достижении конца файла
            while ((byteData = inputStream.read()) != -1) {
                counter++;
                System.out.printf("Байт #%03d: %3d (0x%02X) -> символ: '%c'%n",
                    counter, byteData, byteData, 
                    (byteData >= 32 && byteData <= 126) ? (char)byteData : '.');
            }
            System.out.println("\nВсего прочитано байт: " + counter);
            
        } catch (IOException e) {
            System.err.println("Ошибка при чтении файла: " + e.getMessage());
        }
        
        // 2. Использование read(byte[] buffer) - чтение в массив байт
        System.out.println("\n2. Чтение файла блоками (массивами байт):");
        try (InputStream inputStream = new FileInputStream("test_data.txt")) {
            byte[] buffer = new byte[10]; // Буфер на 10 байт
            int bytesRead;
            int totalBytes = 0;
            
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                totalBytes += bytesRead;
                System.out.printf("Прочитано байт: %d | Данные: ", bytesRead);
                
                // Выводим байты
                for (int i = 0; i < bytesRead; i++) {
                    System.out.printf("%02X ", buffer[i]);
                }
                
                // Выводим как символы
                System.out.print("| Текст: \"");
                for (int i = 0; i < bytesRead; i++) {
                    char c = (char) buffer[i];
                    System.out.print((c >= 32 && c <= 126) ? c : '.');
                }
                System.out.println("\"");
            }
            System.out.println("Всего прочитано байт: " + totalBytes);
            
        } catch (IOException e) {
            System.err.println("Ошибка при чтении файла: " + e.getMessage());
        }
        
        // 3. Использование read(byte[] buffer, int offset, int length)
        System.out.println("\n3. Чтение файла с указанием смещения и длины:");
        try (InputStream inputStream = new FileInputStream("test_data.txt")) {
            byte[] buffer = new byte[20];
            
            // Читаем первые 5 байт в начало массива
            int bytesRead1 = inputStream.read(buffer, 0, 5);
            System.out.println("Прочитано первых " + bytesRead1 + " байт");
            
            // Читаем следующие 5 байт, начиная с позиции 5 в массиве
            int bytesRead2 = inputStream.read(buffer, 5, 5);
            System.out.println("Прочитано следующих " + bytesRead2 + " байт");
            
            System.out.print("Все данные в буфере: ");
            for (int i = 0; i < bytesRead1 + bytesRead2; i++) {
                System.out.printf("%02X ", buffer[i]);
            }
            
        } catch (IOException e) {
            System.err.println("Ошибка при чтении файла: " + e.getMessage());
        }
        
        // Удаляем тестовый файл
        deleteTestFile();
    }
    
    private static void createTestFile() {
        try (java.io.FileOutputStream fos = new java.io.FileOutputStream("test_data.txt")) {
            String text = "Hello Java Streams! 123\nЭто тестовые данные.";
            fos.write(text.getBytes());
        } catch (IOException e) {
            System.err.println("Ошибка при создании файла: " + e.getMessage());
        }
    }
    
    private static void deleteTestFile() {
        java.io.File file = new java.io.File("test_data.txt");
        if (file.exists()) {
            file.delete();
        }
    }
}