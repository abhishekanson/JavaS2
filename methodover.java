public class methodover {
    public static void main(String args[]) {
        Shape obj1 = new Shape();
        obj1.area(0.23);
        obj1.area(2);
        obj1.area(2, 3);
    }
}

class Shape {

    // Area of square
    void area(int a) {
        System.out.println("Area of square is: " + (a * a));
    }

    // Area of rectangle
    void area(int length, int breadth) {
        System.out.println("Area of rectangle is: " + (length * breadth));
    }

    // Area of circle
    void area(double r) {
        System.out.println("Area of circle is: " + (r * r * 3.14));
    }
}
