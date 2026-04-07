class A {

    void display() {
        System.out.println("I am a parent");
    }
}

class B extends A {
    void display() {
        System.out.println("I am a child 1");
    }
}

class C extends A {
    void display() {
        System.out.println("I am a child 2");
    }
}

public class InhMethOverride {
    public static void main(String[] args) {
        A ob = new A();
        ob.display();
        ob = new B();
        ob.display();
        ob = new C();
        ob.display();
    }
}