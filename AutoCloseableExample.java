import java.io.FileInputStream;
import java.io.IOException;

// 1. Создаем собственный класс, реализующий AutoCloseable
class DatabaseConnection implements AutoCloseable {
    private boolean isOpen;
    private String connectionName;
    
    public DatabaseConnection(String name) {
        this.connectionName = name;
        this.isOpen = true;
        System.out.println("Соединение с БД '" + connectionName + "' установлено");
    }
    
    public void executeQuery(String query) {
        if (!isOpen) {
            throw new IllegalStateException("Соединение закрыто!");
        }
        System.out.println("Выполняем запрос: " + query);
    }
    
    @Override
    public void close() {
        if (isOpen) {
            isOpen = false;
            System.out.println("Соединение с БД '" + connectionName + "' закрыто");
            // Здесь могла бы быть реальная логика закрытия:
            // - Закрытие сокета
            // - Возврат соединения в пул
            // - Освобождение ресурсов
        }
    }
    
    // Дополнительные методы
    public boolean isOpen() {
        return isOpen;
    }
}

// 2. Еще один пример с ресурсами, требующими очистки
class ResourceManager implements AutoCloseable {
    private int resourceId;
    
    public ResourceManager(int id) {
        this.resourceId = id;
        System.out.println("Ресурс #" + id + " выделен");
    }
    
    public void use() {
        System.out.println("Используем ресурс #" + resourceId);
    }
    
    @Override
    public void close() {
        System.out.println("Ресурс #" + resourceId + " освобожден");
    }
}

// 3. Пример с наследованием
class LoggingResource extends ResourceManager {
    private String logFile;
    
    public LoggingResource(int id, String logFile) {
        super(id);
        this.logFile = logFile;
        System.out.println("Логирование в файл: " + logFile);
    }
    
    @Override
    public void close() {
        System.out.println("Закрываем лог-файл: " + logFile);
        super.close(); // Важно вызвать close() родителя
    }
}

public class AutoCloseableExample {
    public static void main(String[] args) {
        System.out.println("=== Демонстрация AutoCloseable ===\n");
        
        // Пример 1: Использование try-with-resources с одним ресурсом
        System.out.println("1. Try-with-resources с одним ресурсом:");
        try (DatabaseConnection conn = new DatabaseConnection("ProductionDB")) {
            conn.executeQuery("SELECT * FROM users");
            conn.executeQuery("UPDATE accounts SET balance = 1000");
        } // conn.close() вызывается автоматически здесь
        catch (Exception e) {
            System.err.println("Ошибка: " + e.getMessage());
        }
        
        System.out.println("\n2. Try-with-resources с несколькими ресурсами:");
        // Пример 2: Несколько ресурсов закрываются в обратном порядке
        try (ResourceManager res1 = new ResourceManager(1);
             ResourceManager res2 = new ResourceManager(2);
             LoggingResource res3 = new LoggingResource(3, "app.log")) {
            
            res1.use();
            res2.use();
            res3.use();
            
            // Исключение в середине блока
            // throw new RuntimeException("Тестовое исключение");
            
        } catch (Exception e) {
            System.err.println("Произошло исключение: " + e.getMessage());
        } // Все ресурсы закрываются автоматически
        
        // Пример 3: Сравнение с традиционным try-catch-finally
        System.out.println("\n3. Сравнение с традиционным подходом:");
        
        // Старый способ (до Java 7)
        DatabaseConnection oldConn = null;
        try {
            oldConn = new DatabaseConnection("OldDB");
            oldConn.executeQuery("SELECT 1");
        } catch (Exception e) {
            System.err.println("Ошибка: " + e.getMessage());
        } finally {
            if (oldConn != null) {
                try {
                    oldConn.close();
                } catch (Exception e) {
                    // Игнорируем ошибки при закрытии
                }
            }
        }
        
        // Новый способ (Java 7+)
        try (DatabaseConnection newConn = new DatabaseConnection("NewDB")) {
            newConn.executeQuery("SELECT 2");
        } catch (Exception e) {
            System.err.println("Ошибка: " + e.getMessage());
        }
        
        // Пример 4: Использование с стандартными классами Java
        System.out.println("\n4. AutoCloseable в стандартной библиотеке:");
        
        try (FileInputStream fis = new FileInputStream("pom.xml")) { // если файл существует
            byte[] buffer = new byte[1024];
            int bytesRead = fis.read(buffer);
            System.out.println("Прочитано " + bytesRead + " байт из файла");
        } catch (IOException e) {
            System.out.println("Файл не найден, но ресурсы все равно корректно закрылись");
        }
        
        // Пример 5: Ручное использование AutoCloseable
        System.out.println("\n5. Ручное управление ресурсами:");
        ResourceManager manualResource = new ResourceManager(99);
        try {
            manualResource.use();
        } finally {
            // Ручной вызов close() в finally
            manualResource.close();
        }
        
        // Пример 6: AutoCloseable с suppressed исключениями
        System.out.println("\n6. AutoCloseable и suppressed исключения:");
        try (ProblematicResource problematic = new ProblematicResource()) {
            throw new RuntimeException("Основное исключение в try-блоке");
        } catch (Exception e) {
            System.out.println("Поймано исключение: " + e.getMessage());
            System.out.println("Подавленные исключения:");
            for (Throwable suppressed : e.getSuppressed()) {
                System.out.println("  - " + suppressed.getMessage());
            }
        }
    }
}

// Класс, который генерирует исключение при закрытии
class ProblematicResource implements AutoCloseable {
    public ProblematicResource() {
        System.out.println("Проблемный ресурс создан");
    }
    
    @Override
    public void close() {
        System.out.println("Закрываем проблемный ресурс...");
        throw new RuntimeException("Ошибка при закрытии ресурса!");
    }
}