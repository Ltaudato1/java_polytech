/**
 * Узел дерева Хаффмана
 */
public class HuffmanNode implements Comparable<HuffmanNode> {
    byte value;           // Символ (если это листовой узел)
    int frequency;        // Частота встречаемости
    HuffmanNode left;     // Левое поддерево
    HuffmanNode right;    // Правое поддерево

    /**
     * Конструктор для листового узла
     */
    public HuffmanNode(byte value, int frequency) {
        this.value = value;
        this.frequency = frequency;
        this.left = null;
        this.right = null;
    }

    /**
     * Конструктор для внутреннего узла
     */
    public HuffmanNode(int frequency, HuffmanNode left, HuffmanNode right) {
        this.value = 0;
        this.frequency = frequency;
        this.left = left;
        this.right = right;
    }

    /**
     * Проверка, является ли узел листовым
     */
    public boolean isLeaf() {
        return left == null && right == null;
    }

    /**
     * Сравнение узлов по частоте для приоритетной очереди
     */
    @Override
    public int compareTo(HuffmanNode other) {
        return Integer.compare(this.frequency, other.frequency);
    }
}
