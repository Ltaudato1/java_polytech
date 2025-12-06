/**
 * Пользовательское проверяемое исключение (checked exception) для ошибок валидации данных.
 * Наследуется от Exception, поэтому требует обязательной обработки (try-catch или throws).
 */
public class ValidationException extends Exception {
    
    // Поля для хранения дополнительной информации
    private final String fieldName;
    private final Object invalidValue;
    private final String validationRule;
    
    // ---------- Стандартные конструкторы ----------
    
    /**
     * 1. Конструктор без параметров (по умолчанию)
     * Используется, когда не нужны дополнительные детали
     */
    public ValidationException() {
        super("Ошибка валидации данных");
        this.fieldName = null;
        this.invalidValue = null;
        this.validationRule = null;
    }
    
    /**
     * 2. Конструктор только с сообщением об ошибке
     * @param message описание ошибки
     */
    public ValidationException(String message) {
        super(message);
        this.fieldName = null;
        this.invalidValue = null;
        this.validationRule = null;
    }
    
    /**
     * 3. Конструктор с сообщением и причиной (цепочка исключений)
     * @param message описание ошибки
     * @param cause оригинальное исключение, которое вызвало эту ошибку
     */
    public ValidationException(String message, Throwable cause) {
        super(message, cause);
        this.fieldName = null;
        this.invalidValue = null;
        this.validationRule = null;
    }
    
    // ---------- Специальные конструкторы ----------
    
    /**
     * 4. Конструктор с детальной информацией о поле
     * @param fieldName имя поля с ошибкой
     * @param invalidValue недопустимое значение
     * @param validationRule правило валидации, которое было нарушено
     */
    public ValidationException(String fieldName, Object invalidValue, String validationRule) {
        super(String.format(
            "Ошибка валидации поля '%s': значение '%s' не соответствует правилу '%s'",
            fieldName, invalidValue, validationRule
        ));
        this.fieldName = fieldName;
        this.invalidValue = invalidValue;
        this.validationRule = validationRule;
    }
    
    /**
     * 5. Конструктор с детальной информацией и причиной
     */
    public ValidationException(String fieldName, Object invalidValue, 
                               String validationRule, Throwable cause) {
        super(String.format(
            "Ошибка валидации поля '%s': значение '%s' не соответствует правилу '%s'",
            fieldName, invalidValue, validationRule
        ), cause);
        this.fieldName = fieldName;
        this.invalidValue = invalidValue;
        this.validationRule = validationRule;
    }
    
    // ---------- Геттеры ----------
    
    public String getFieldName() {
        return fieldName;
    }
    
    public Object getInvalidValue() {
        return invalidValue;
    }
    
    public String getValidationRule() {
        return validationRule;
    }
    
    // ---------- Переопределение методов ----------
    
    @Override
    public String toString() {
        if (fieldName != null) {
            return String.format("ValidationException{field='%s', value='%s', rule='%s', message='%s'}",
                fieldName, invalidValue, validationRule, getMessage());
        }
        return super.toString();
    }
}