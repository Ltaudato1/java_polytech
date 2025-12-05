class A {
    int a;
    int b;
    int c;
    int z;

    public A() {
        z = 1;
    }

    public A(int a) {
        this();     // Вызов конструктора без параметров
        this.a = a;
    }

    public A(int a, int b) {
        this(a);    // Вызов конструктора с одним параметром
        this.b = b;
    }

    public A(int a, int b, int c) {
        this(a, b); // Вызов конструктора с двумя параметрами
        this.c = c;
    }
}