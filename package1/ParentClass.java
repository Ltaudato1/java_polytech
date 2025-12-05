package package1;

public class ParentClass {
    // public - доступен везде
    public String publicField = "public поле";
    
    // protected - доступен в том же пакете и у наследников
    protected String protectedField = "protected поле";
    
    // default (package-private) - доступен только в том же пакете
    String defaultField = "default поле";
    
    // private - доступен только внутри этого класса
    private String privateField = "private поле";
    
    // Конструкторы с разными уровнями доступа
    public ParentClass() {
        System.out.println("public конструктор ParentClass");
    }
    
    protected ParentClass(int i) {
        System.out.println("protected конструктор ParentClass");
    }
    
    ParentClass(String s) {
        System.out.println("default конструктор ParentClass");
    }
    
    private ParentClass(boolean b) {
        System.out.println("private конструктор ParentClass");
    }
    
    // Методы с разными уровнями доступа
    public void publicMethod() {
        System.out.println("public метод ParentClass");
        // private поле доступно внутри класса
        System.out.println("Доступ к privateField изнутри класса: " + privateField);
    }
    
    protected void protectedMethod() {
        System.out.println("protected метод ParentClass");
    }
    
    void defaultMethod() {
        System.out.println("default метод ParentClass");
    }
    
    private void privateMethod() {
        System.out.println("private метод ParentClass");
    }
    
    // Метод для демонстрации доступа к приватным членам внутри класса
    public void demonstratePrivateAccess() {
        // Внутри класса доступны все члены, включая private
        System.out.println("\nДемонстрация доступа внутри ParentClass:");
        System.out.println("privateField: " + privateField);
        privateMethod();
        
        // Вызов приватного конструктора
        // new ParentClass(true); // Раскомментировать для демонстрации
    }
}
