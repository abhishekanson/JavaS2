class complex1
{
    int real;
    int img;
    complex1(int val)
    {
        real=val;
        img=val;
    }
    complex1(int r,int i)
    {

        real=r;
        img=i;
    }
    void display()
    {
        System.out.println(real + " +" + img+"i");
    }
}
public class constructoroverloading
{
    public static void main(String[] args) {
        complex1 ob =new complex1(5,3);
        complex1 ob2=new complex1(3);
        ob.display();
        ob2.display();


        
    }
}
