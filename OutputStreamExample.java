import java.io.FileOutputStream;
import java.io.OutputStream;
import java.io.IOException;

public class OutputStreamExample {
    public static void main(String[] args) {
        System.out.println("=== Демонстрация метода write() класса OutputStream ===\n");
        
        String fileName = "output_example.txt";
        
        // 1. Использование write(int b) - запись одного байта
        System.out.println("1. Запись по одному байту с помощью write(int):");
        try (OutputStream outputStream = new FileOutputStream(fileName)) {
            String text = "Hello World!";
            
            System.out.println("Записываем строку: \"" + text + "\"");
            System.out.print("Байты: ");
            
            for (int i = 0; i < text.length(); i++) {
                char c = text.charAt(i);
                int byteValue = c; // Получаем ASCII-код символа
                
                // Записываем один байт
                outputStream.write(byteValue);
                
                System.out.printf("%d (0x%02X) ", byteValue, byteValue);
            }
            
            // Добавим перенос строки
            outputStream.write('\n');
            System.out.println("\nФайл успешно записан.");
            
        } catch (IOException e) {
            System.err.println("Ошибка при записи файла: " + e.getMessage());
        }
        
        // 2. Использование write(byte[] b) - запись массива байт
        System.out.println("\n2. Запись массива байт:");
        try (OutputStream outputStream = new FileOutputStream(fileName, true)) { // true - дозапись
            byte[] data = {65, 66, 67, 68, 69, 10}; // A, B, C, D, E, \n
            System.out.print("Записываем массив байт: ");
            for (byte b : data) {
                System.out.printf("%d ", b & 0xFF);
            }
            
            outputStream.write(data);
            System.out.println("\nМассив байт записан в файл.");
            
        } catch (IOException e) {
            System.err.println("Ошибка при записи файла: " + e.getMessage());
        }
        
        // 3. Использование write(byte[] b, int off, int len)
        System.out.println("\n3. Запись части массива байт:");
        try (OutputStream outputStream = new FileOutputStream(fileName, true)) {
            byte[] fullData = {70, 71, 72, 73, 74, 75, 76, 10}; // F, G, H, I, J, K, L, \n
            
            System.out.print("Полный массив: ");
            for (byte b : fullData) {
                System.out.printf("%d ", b & 0xFF);
            }
            
            // Записываем только элементы с 1 по 4 (G, H, I, J)
            outputStream.write(fullData, 1, 4);
            System.out.println("\nЗаписаны элементы [1-4]: G, H, I, J");
            
        } catch (IOException e) {
            System.err.println("Ошибка при записи файла: " + e.getMessage());
        }
        
        // 4. Демонстрация записи разных типов данных
        System.out.println("\n4. Запись разных типов данных:");
        try (OutputStream outputStream = new FileOutputStream("binary_data.bin")) {
            // Записываем разные типы данных как последовательность байт
            
            // Целое число (4 байта)
            int number = 123456789;
            System.out.println("Записываем целое число: " + number);
            outputStream.write((number >> 24) & 0xFF); // Старший байт
            outputStream.write((number >> 16) & 0xFF);
            outputStream.write((number >> 8) & 0xFF);
            outputStream.write(number & 0xFF);         // Младший байт
            
            // Символы
            char[] chars = {'J', 'a', 'v', 'a'};
            System.out.print("Записываем символы: ");
            for (char c : chars) {
                System.out.print(c + " ");
                outputStream.write(c);
            }
            
            // Строка
            String str = "\nEnd of file";
            System.out.println("\nЗаписываем строку: \"" + str + "\"");
            outputStream.write(str.getBytes());
            
            System.out.println("Бинарный файл создан.");
            
        } catch (IOException e) {
            System.err.println("Ошибка при записи файла: " + e.getMessage());
        }
        
        // 5. Чтение созданных файлов для проверки
        System.out.println("\n5. Содержимое созданных файлов:");
        try (java.io.InputStream is = new java.io.FileInputStream(fileName)) {
            System.out.println("Файл " + fileName + ":");
            int byteData;
            while ((byteData = is.read()) != -1) {
                System.out.print((char) byteData);
            }
        } catch (IOException e) {
            System.err.println("Ошибка при чтении файла: " + e.getMessage());
        }
        
        // Удаляем временные файлы
        deleteFile(fileName);
        deleteFile("binary_data.bin");
    }
    
    private static void deleteFile(String fileName) {
        java.io.File file = new java.io.File(fileName);
        if (file.exists()) {
            file.delete();
        }
    }
}