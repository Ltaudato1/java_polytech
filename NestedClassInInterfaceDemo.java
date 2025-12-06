// Пример 1: Вложенный класс в интерфейсе
interface Vehicle {
    // Статическое поле интерфейса
    String TYPE = "Транспортное средство";
    
    // Метод интерфейса (не статический)
    void move();
    
    // Вложенный статический класс внутри интерфейса
    static class Engine {
        private String model;
        
        public Engine(String model) {
            this.model = model;
        }
        
        public void start() {
            System.out.println("Двигатель " + model + " запущен");
        }
        
        public static void showType() {
            System.out.println("Тип: " + Vehicle.TYPE);
        }
    }
}

// Пример 2: Вложенный класс в интерфейсе с реализацией
interface Database {
    // Вложенный статический класс
    class Connection {
        private String url;
        private String user;
        
        public Connection(String url, String user) {
            this.url = url;
            this.user = user;
        }
        
        public void connect() {
            System.out.println("Подключение к " + url + " под пользователем " + user);
        }
        
        public static void printInfo() {
            System.out.println("Вложенный класс Connection в интерфейсе Database");
        }
    }
    
    void query(String sql);
}

// Реализация интерфейса Database
class MySQLDatabase implements Database {
    @Override
    public void query(String sql) {
        System.out.println("Выполняем запрос MySQL: " + sql);
    }
}

public class NestedClassInInterfaceDemo {
    public static void main(String[] args) {
        System.out.println("=== Пример 1: Вложенный класс Engine в интерфейсе Vehicle ===\n");
        
        // Способ 1: Создание объекта вложенного класса напрямую через интерфейс
        Vehicle.Engine engine1 = new Vehicle.Engine("V8");
        engine1.start(); // Вызов метода нестатического вложенного класса
        
        // Способ 2: Вызов статического метода вложенного класса
        Vehicle.Engine.showType();
        
        System.out.println("\n=== Пример 2: Вложенный класс Connection в интерфейсе Database ===\n");
        
        // Создание объекта вложенного класса
        Database.Connection connection = new Database.Connection(
            "jdbc:mysql://localhost:3306/test", 
            "admin"
        );
        connection.connect();
        
        // Вызов статического метода
        Database.Connection.printInfo();
        
        // Использование интерфейса и его реализации
        Database db = new MySQLDatabase();
        db.query("SELECT * FROM users");
        
        System.out.println("\n=== Дополнительные варианты вызова ===\n");
        
        // Можно использовать import static для удобства
        // import static com.example.Vehicle.Engine;
        // Тогда можно создавать так: Engine engine = new Engine("V6");
        
        // Вложенный класс можно использовать как обычный класс
        Vehicle.Engine[] engines = {
            new Vehicle.Engine("V6"),
            new Vehicle.Engine("V8"),
            new Vehicle.Engine("Electric")
        };
        
        for (Vehicle.Engine e : engines) {
            e.start();
        }
    }
}