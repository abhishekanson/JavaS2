class shape
{
    void area(double r) 
    {
        System.out.println("area of circle: "+3.14*r*r);
    }
    void area(int a)
    {
         System.out.println("area of square: "+a*a);
    }
    void area(int l,int b)
    {
          System.out.println("area of rectangle: "+l*b);
    }
}
public class functionoverloading
{
    public static void main(String args[])
    {
        shape ob = new shape();
        ob.area(5.3);
        ob.area(5);
        ob.area(4,3);
        
    }
}