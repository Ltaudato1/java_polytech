import java.io.IOException;

/**
 * Главный класс для управления кодированием и декодированием файлов методом Хаффмана
 * 
 * Использование:
 *   java HuffmanCoder -encode <input_file> <output_file>
 *   java HuffmanCoder -decode <input_file> <output_file>
 */
public class HuffmanCoder {
    
    public static void main(String[] args) {
        if (args.length < 3) {
            printUsage();
            System.exit(1);
        }
        
        String command = args[0];
        String inputFile = args[1];
        String outputFile = args[2];
        
        try {
            if (command.equalsIgnoreCase("-encode") || command.equalsIgnoreCase("encode")) {
                System.out.println("Начинаю кодирование файла: " + inputFile);
                HuffmanEncoder.encode(inputFile, outputFile);
                System.out.println("Кодирование успешно завершено!");
            } 
            else if (command.equalsIgnoreCase("-decode") || command.equalsIgnoreCase("decode")) {
                System.out.println("Начинаю декодирование файла: " + inputFile);
                HuffmanDecoder.decode(inputFile, outputFile);
            }
            else {
                System.out.println("Неизвестная команда: " + command);
                printUsage();
                System.exit(1);
            }
        } catch (IOException e) {
            System.err.println("Ошибка при обработке файла: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        } catch (IllegalArgumentException e) {
            System.err.println("Ошибка: " + e.getMessage());
            System.exit(1);
        }
    }
    
    private static void printUsage() {
        System.out.println("\nИспользование: java HuffmanCoder <команда> <входной_файл> <выходной_файл>");
        System.out.println("\nКоманды:");
        System.out.println("  -encode    Кодировать файл методом Хаффмана");
        System.out.println("  -decode    Декодировать файл, закодированный методом Хаффмана");
        System.out.println("\nПримеры:");
        System.out.println("  java HuffmanCoder -encode test.txt test.huff");
        System.out.println("  java HuffmanCoder -decode test.huff test_decoded.txt");
    }
}
