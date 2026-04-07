class A
{
    void display()
    {
        System.out.println("i m parent");
    }
}
class B extends A
{
    void display()
    {
        System.out.println("i m a child1");
    }
}
class c extends A
{
    void display()
    {
        System.out.println("i m a child2");
    }

}
public class inheritanceoverriding
{
    public static void main(String[] args) {
        A ob=new A();
        ob.display();
        ob=new B();
        ob.display();
        ob=new c();
        ob.display();
    }
}