// Класс с использованием enum с инициализацией
class Card {
    // Перечисление с инициализацией через конструктор
    enum Suit {
        HEARTS("♥", "Черви"),
        DIAMONDS("♦", "Бубны"),
        CLUBS("♣", "Трефы"),
        SPADES("♠", "Пики");
        
        private final String symbol;
        private final String russianName;
        
        // Конструктор enum
        Suit(String symbol, String russianName) {
            this.symbol = symbol;
            this.russianName = russianName;
        }
        
        public String getSymbol() {
            return symbol;
        }
        
        public String getRussianName() {
            return russianName;
        }
    }
    
    private Suit suit;
    private String value;
    
    public Card(Suit suit, String value) {
        this.suit = suit;
        this.value = value;
    }
    
    @Override
    public String toString() {
        return value + suit.getSymbol();
    }
}

// Демонстрация использования
class EnumExample1 {
    public static void main(String[] args) {
        Card card = new Card(Card.Suit.HEARTS, "A");
        System.out.println(card); // Выведет: A♥
        
        // Использование методов enum
        System.out.println(Card.Suit.HEARTS.getRussianName()); // Выведет: Черви
    }
}