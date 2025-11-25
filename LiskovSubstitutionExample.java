/**
 * Пример принципа подстановки Барбары Лисков (Liskov Substitution Principle)
 * 
 * Принцип гласит: объекты подклассов должны корректно заменять объекты
 * базовых классов без нарушения работы программы.
 */

// ============= ПРАВИЛЬНЫЙ ПРИМЕР (соответствует LSP) =============

// Базовый класс для геометрических фигур
abstract class Shape {
    abstract double getArea();
    abstract double getPerimeter();
}

// Конкретные реализации фигур
class Rectangle extends Shape {
    private double width;
    private double height;
    
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }
    
    public void setWidth(double width) {
        this.width = width;
    }
    
    public void setHeight(double height) {
        this.height = height;
    }
    
    @Override
    public double getArea() {
        return width * height;
    }
    
    @Override
    public double getPerimeter() {
        return 2 * (width + height);
    }
}

// Квадрат как частный случай прямоугольника
class Square extends Shape {
    private double side;
    
    public Square(double side) {
        this.side = side;
    }
    
    public void setSide(double side) {
        this.side = side;
    }
    
    @Override
    public double getArea() {
        return side * side;
    }
    
    @Override
    public double getPerimeter() {
        return 4 * side;
    }
}

// ============= НЕПРАВИЛЬНЫЙ ПРИМЕР (нарушает LSP) =============

/**
 * Это пример НЕПРАВИЛЬНОЙ иерархии классов,
 * где Square наследует от Rectangle.
 * Это нарушает LSP, потому что Square не может корректно заменить Rectangle
 */
class RectangleWrong {
    protected double width;
    protected double height;
    
    public RectangleWrong(double width, double height) {
        this.width = width;
        this.height = height;
    }
    
    public void setWidth(double width) {
        this.width = width;
    }
    
    public void setHeight(double height) {
        this.height = height;
    }
    
    public double getArea() {
        return width * height;
    }
}

class SquareWrong extends RectangleWrong {
    // Проблема: Square должен иметь равные стороны
    // но setWidth и setHeight наследуются от Rectangle
    // и позволяют задать разные значения
    
    public SquareWrong(double side) {
        super(side, side);
    }
    
    @Override
    public void setWidth(double width) {
        this.width = width;
        this.height = width; // Попытка сохранить инвариант
    }
    
    @Override
    public void setHeight(double height) {
        this.height = height;
        this.width = height; // Попытка сохранить инвариант
    }
}

// ============= ДЕМОНСТРАЦИЯ =============

public class LiskovSubstitutionExample {
    
    // Метод, который работает с Shape (интерфейс)
    // Этот метод должен работать со всеми подклассами Shape
    static void printShapeInfo(Shape shape) {
        System.out.println("Area: " + shape.getArea());
        System.out.println("Perimeter: " + shape.getPerimeter());
        System.out.println();
    }
    
    // Демонстрация проблемы с неправильной иерархией
    static void demonstrateViolation() {
        System.out.println("=== ДЕМОНСТРАЦИЯ НАРУШЕНИЯ LSP ===\n");
        
        RectangleWrong rect = new RectangleWrong(5, 10);
        System.out.println("Rectangle 5x10:");
        System.out.println("Area = " + rect.getArea()); // 50
        
        // Изменяем ширину
        rect.setWidth(3);
        System.out.println("After setWidth(3):");
        System.out.println("Area = " + rect.getArea()); // 30 (3 * 10) - ожидаемо
        System.out.println();
        
        // Теперь используем Square вместо Rectangle
        SquareWrong square = new SquareWrong(5);
        System.out.println("Square with side 5:");
        System.out.println("Area = " + square.getArea()); // 25
        
        // Проблема: когда мы вызываем setWidth, ожидаемое поведение нарушается
        square.setWidth(3);
        System.out.println("After setWidth(3) on Square:");
        System.out.println("Expected area = 3 * 5 = 15");
        System.out.println("Actual area = " + square.getArea()); // 9 (3 * 3)
        System.out.println("НАРУШЕНИЕ: Square не может заменить Rectangle!");
        System.out.println();
    }
    
    // Демонстрация правильной реализации
    static void demonstrateCorrectImplementation() {
        System.out.println("=== ПРАВИЛЬНАЯ РЕАЛИЗАЦИЯ (соответствует LSP) ===\n");
        
        // Список фигур
        Shape[] shapes = {
            new Rectangle(5, 10),
            new Square(5),
            new Rectangle(3, 7),
            new Square(4)
        };
        
        // Rectangle и Square одинаково хорошо работают как Shape
        for (int i = 0; i < shapes.length; i++) {
            System.out.println("Shape " + (i + 1) + ":");
            printShapeInfo(shapes[i]);
        }
        
        System.out.println("=== ПОДСЧЁТ ОБЩЕЙ ПЛОЩАДИ ===");
        double totalArea = 0;
        for (Shape shape : shapes) {
            totalArea += shape.getArea();
        }
        System.out.println("Total area: " + totalArea);
    }
    
    public static void main(String[] args) {
        System.out.println("ПРИНЦИП ПОДСТАНОВКИ БАРБАРЫ ЛИСКОВ\n");
        System.out.println("Liskov Substitution Principle (LSP):\n");
        System.out.println("Объекты подклассов должны правильно заменять");
        System.out.println("объекты базовых классов, не нарушая работу программы.\n");
        System.out.println("=".repeat(50) + "\n");
        
        demonstrateViolation();
        System.out.println("=".repeat(50) + "\n");
        
        demonstrateCorrectImplementation();
    }
}
