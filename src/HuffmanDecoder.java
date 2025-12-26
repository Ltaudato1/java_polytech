import java.io.*;
import java.util.*;

/**
 * Класс для декодирования файлов, закодированных методом Хаффмана
 */
public class HuffmanDecoder {
    
    /**
     * Декодирует файл и сохраняет результат
     */
    public static void decode(String inputFile, String outputFile) throws IOException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(inputFile))) {
            // Читаем таблицу кодов
            int uniqueSymbols = ois.readInt();
            Map<String, Byte> reverseCodes = new HashMap<>();
            
            for (int i = 0; i < uniqueSymbols; i++) {
                byte symbol = ois.readByte();
                String code = ois.readUTF();
                reverseCodes.put(code, symbol);
            }
            
            // Читаем количество закодированных бит
            int totalBits = ois.readInt();
            
            // Читаем закодированные данные
            int dataLength = ois.readInt();
            byte[] encodedData = new byte[dataLength];
            ois.readFully(encodedData);
            
            // Преобразуем байты в битовую строку
            String bits = bytesToBits(encodedData, totalBits);
            
            // Декодируем данные
            List<Byte> decodedData = decodeData(bits, reverseCodes);
            
            // Сохраняем результат
            saveDecodedFile(outputFile, decodedData);
            
            // Выводим информацию о декодировании
            printDecodingInfo(inputFile, outputFile, encodedData.length, decodedData.size(), uniqueSymbols);
        }
    }

    /**
     * Преобразует байты в битовую строку
     */
    private static String bytesToBits(byte[] bytes, int totalBits) {
        StringBuilder bits = new StringBuilder();
        for (int i = 0; i < totalBits; i++) {
            int byteIndex = i / 8;
            int bitIndex = 7 - (i % 8);
            boolean bitValue = ((bytes[byteIndex] >> bitIndex) & 1) == 1;
            bits.append(bitValue ? '1' : '0');
        }
        return bits.toString();
    }

    /**
     * Декодирует битовую строку в последовательность символов
     */
    private static List<Byte> decodeData(String bits, Map<String, Byte> reverseCodes) {
        List<Byte> result = new ArrayList<>();
        StringBuilder currentCode = new StringBuilder();
        
        for (char bit : bits.toCharArray()) {
            currentCode.append(bit);
            
            if (reverseCodes.containsKey(currentCode.toString())) {
                result.add(reverseCodes.get(currentCode.toString()));
                currentCode = new StringBuilder();
            }
        }
        
        return result;
    }

    /**
     * Сохраняет декодированный файл
     */
    private static void saveDecodedFile(String outputFile, List<Byte> data) throws IOException {
        try (FileOutputStream fos = new FileOutputStream(outputFile)) {
            for (byte b : data) {
                fos.write(b);
            }
        }
    }

    /**
     * Выводит информацию о декодировании
     */
    private static void printDecodingInfo(String inputFile, String outputFile,
                                         int encodedSize, int decodedSize, int uniqueSymbols) {
        System.out.println("\n=== ИНФОРМАЦИЯ О ДЕКОДИРОВАНИИ ===");
        System.out.println("Входной файл: " + inputFile);
        System.out.println("Выходной файл: " + outputFile);
        System.out.println("Закодированный размер: " + encodedSize + " байт");
        System.out.println("Декодированный размер: " + decodedSize + " байт");
        System.out.println("Количество различных символов: " + uniqueSymbols);
        System.out.println("Декодирование успешно завершено!");
    }
}
