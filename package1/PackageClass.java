package package1;

class PackageClass {  // default (package-private) класс
    // Класс без модификатора доступен только в том же пакете
    void test() {
        ParentClass parent = new ParentClass();
        System.out.println("Класс с default доступом в том же пакете имеет доступ:");
        System.out.println("publicField: " + parent.publicField);
        System.out.println("protectedField: " + parent.protectedField);
        System.out.println("defaultField: " + parent.defaultField);
    }
}