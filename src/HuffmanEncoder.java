import java.io.*;
import java.util.*;

/**
 * Класс для кодирования файлов по методу Хаффмана
 */
public class HuffmanEncoder {
    
    /**
     * Кодирует файл и сохраняет результат
     */
    public static void encode(String inputFile, String outputFile) throws IOException {
        // Читаем исходный файл
        byte[] inputData = readFile(inputFile);
        
        if (inputData.length == 0) {
            throw new IllegalArgumentException("Входной файл пуст");
        }

        // Подсчитываем частоту встречаемости каждого байта
        Map<Byte, Integer> frequencyMap = new HashMap<>();
        for (byte b : inputData) {
            frequencyMap.put(b, frequencyMap.getOrDefault(b, 0) + 1);
        }

        // Строим дерево Хаффмана
        HuffmanNode root = buildHuffmanTree(frequencyMap);

        // Генерируем коды Хаффмана
        Map<Byte, String> huffmanCodes = new HashMap<>();
        generateHuffmanCodes(root, "", huffmanCodes);

        // Кодируем данные
        StringBuilder encodedBits = new StringBuilder();
        for (byte b : inputData) {
            encodedBits.append(huffmanCodes.get(b));
        }

        // Преобразуем битовую строку в байты
        byte[] encodedData = bitsToBytes(encodedBits.toString());

        // Сохраняем в файл
        saveEncodedFile(outputFile, root, frequencyMap, huffmanCodes, encodedBits.toString().length(), encodedData);

        // Выводим информацию о кодировании
        printEncodingInfo(inputFile, outputFile, inputData.length, encodedData.length, huffmanCodes);
    }

    /**
     * Читает содержимое файла
     */
    private static byte[] readFile(String filename) throws IOException {
        File file = new File(filename);
        byte[] data = new byte[(int) file.length()];
        try (FileInputStream fis = new FileInputStream(file)) {
            fis.read(data);
        }
        return data;
    }

    /**
     * Строит дерево Хаффмана из карты частот
     */
    private static HuffmanNode buildHuffmanTree(Map<Byte, Integer> frequencyMap) {
        PriorityQueue<HuffmanNode> pq = new PriorityQueue<>();
        
        for (Map.Entry<Byte, Integer> entry : frequencyMap.entrySet()) {
            pq.offer(new HuffmanNode(entry.getKey(), entry.getValue()));
        }

        while (pq.size() > 1) {
            HuffmanNode left = pq.poll();
            HuffmanNode right = pq.poll();
            HuffmanNode parent = new HuffmanNode(left.frequency + right.frequency, left, right);
            pq.offer(parent);
        }

        return pq.poll();
    }

    /**
     * Генерирует коды Хаффмана для каждого символа
     */
    private static void generateHuffmanCodes(HuffmanNode node, String code, 
                                            Map<Byte, String> huffmanCodes) {
        if (node == null) return;

        if (node.isLeaf()) {
            huffmanCodes.put(node.value, code.isEmpty() ? "0" : code);
        } else {
            generateHuffmanCodes(node.left, code + "0", huffmanCodes);
            generateHuffmanCodes(node.right, code + "1", huffmanCodes);
        }
    }

    /**
     * Преобразует строку бит в массив байтов
     */
    private static byte[] bitsToBytes(String bits) {
        int byteCount = (bits.length() + 7) / 8;
        byte[] bytes = new byte[byteCount];
        
        for (int i = 0; i < bits.length(); i++) {
            if (bits.charAt(i) == '1') {
                bytes[i / 8] |= (byte) (1 << (7 - (i % 8)));
            }
        }
        
        return bytes;
    }

    /**
     * Сохраняет закодированный файл с метаданными
     */
    private static void saveEncodedFile(String outputFile, HuffmanNode root, 
                                       Map<Byte, Integer> frequencyMap,
                                       Map<Byte, String> huffmanCodes,
                                       int totalBits, byte[] encodedData) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(outputFile))) {
            // Сохраняем количество различных символов
            oos.writeInt(frequencyMap.size());
            
            // Сохраняем таблицу кодов (символ -> код)
            for (Map.Entry<Byte, String> entry : huffmanCodes.entrySet()) {
                oos.writeByte(entry.getKey());
                oos.writeUTF(entry.getValue());
            }
            
            // Сохраняем количество закодированных бит
            oos.writeInt(totalBits);
            
            // Сохраняем закодированные данные
            oos.writeInt(encodedData.length);
            oos.write(encodedData);
        }
    }

    /**
     * Выводит информацию о кодировании
     */
    private static void printEncodingInfo(String inputFile, String outputFile, 
                                         int originalSize, int encodedSize, 
                                         Map<Byte, String> huffmanCodes) {
        System.out.println("\n=== ИНФОРМАЦИЯ О КОДИРОВАНИИ ===");
        System.out.println("Входной файл: " + inputFile);
        System.out.println("Выходной файл: " + outputFile);
        System.out.println("Исходный размер: " + originalSize + " байт");
        System.out.println("Закодированный размер: " + encodedSize + " байт");
        System.out.printf("Степень сжатия: %.2f%%\n", 
            (1.0 - (double) encodedSize / originalSize) * 100);
        
        System.out.println("\nТаблица кодов Хаффмана:");
        huffmanCodes.entrySet().stream()
            .sorted((a, b) -> Byte.compare(a.getKey(), b.getKey()))
            .forEach(e -> System.out.printf("  '%c' (0x%02X): %s\n", 
                (char) (byte) e.getKey(), e.getKey() & 0xFF, e.getValue()));
    }
}
