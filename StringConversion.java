public class StringConversion {
    public static void main(String[] args) {
        // 1. String → StringBuilder
        String str = "Hello";
        StringBuilder sb = new StringBuilder(str); // через конструктор
        System.out.println("1. String → StringBuilder: " + sb);
        
        // 2. String → StringBuffer
        StringBuffer sbf = new StringBuffer(str); // через конструктор
        System.out.println("2. String → StringBuffer: " + sbf);
        
        // 3. StringBuilder → String
        sb.append(" World");
        String strFromSB = sb.toString(); // метод toString()
        System.out.println("3. StringBuilder → String: " + strFromSB);
        
        // 4. StringBuffer → String
        sbf.append(" Java");
        String strFromSBF = sbf.toString(); // метод toString()
        System.out.println("4. StringBuffer → String: " + strFromSBF);
        
        // 5. StringBuilder → StringBuffer (через String)
        StringBuilder sb2 = new StringBuilder("Test");
        String temp = sb2.toString();
        StringBuffer sbf2 = new StringBuffer(temp);
        System.out.println("5. StringBuilder → StringBuffer: " + sbf2);
        
        // 6. StringBuffer → StringBuilder (через String)
        StringBuffer sbf3 = new StringBuffer("Example");
        String temp2 = sbf3.toString();
        StringBuilder sb3 = new StringBuilder(temp2);
        System.out.println("6. StringBuffer → StringBuilder: " + sb3);
        
        // 7. String → StringBuilder через append (неявное преобразование)
        StringBuilder sb4 = new StringBuilder();
        sb4.append(str); // добавление String к StringBuilder
        System.out.println("7. String → StringBuilder через append: " + sb4);
        
        // 8. String → StringBuffer через append (неявное преобразование)
        StringBuffer sbf4 = new StringBuffer();
        sbf4.append(str); // добавление String к StringBuffer
        System.out.println("8. String → StringBuffer через append: " + sbf4);
        
        // 9. valueOf() - альтернативный способ преобразования
        StringBuilder sb5 = new StringBuilder("Data");
        String str5 = String.valueOf(sb5); // аналог toString()
        System.out.println("9. StringBuilder → String через valueOf: " + str5);
        
        // 10. Проверка содержимого
        String original = "Test";
        StringBuilder sbTest = new StringBuilder(original);
        StringBuffer sbfTest = new StringBuffer(original);
        
        System.out.println("\n10. Сравнение содержимого:");
        System.out.println("Исходная строка: " + original);
        System.out.println("StringBuilder: " + sbTest);
        System.out.println("StringBuffer: " + sbfTest);
        System.out.println("Равны ли по содержимому? " + 
                          original.equals(sbTest.toString()) + " и " + 
                          original.equals(sbfTest.toString()));
    }
}