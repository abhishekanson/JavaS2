import java.util.Scanner;

class complex{
    int real;
    int imag;
    complex(int real,int imag) {
        this.real=real;
        this.imag=imag;
    }
    
    void add(complex c1, complex c2){
        real=c1.real+c2.real;
        imag=c1.imag+c2.imag;
    }

    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter real part of first complex no.: ");
        int r1=sc.nextInt();
        System.out.print("Enter imaginary part of first complex no.: ");
        int im1=sc.nextInt();
        System.out.print("Enter real part of second complex no.: ");
        int r2=sc.nextInt();
        System.out.print("Enter imaginary part of second complex no.: ");
        int im2=sc.nextInt();
        complex c1=new complex(r1, im1);
        complex c2=new complex(r2, im2);

        complex res=new complex(0, 0);
        res.add(c1,c2);
        System.out.println("complex number after addition= "+res.real+"+"+res.imag+"i");
        sc.close();
    }
}