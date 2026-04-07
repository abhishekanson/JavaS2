class employee
{
    int id;
    String name;
    int salary;
    employee(int id,String name,int salary)
    {
        this.id=id;
        this.name=name;
        this.salary=salary;
    }
}
class teacher extends employee
{
    String dept;
    int subjectcode;
    String subjectname;
    teacher(int id,String name,int salary,String dept,int subjectcode,String subjectname)
    {
        super(id,name,salary);
        this.dept=dept;
        this.subjectcode=subjectcode;
        this.subjectname=subjectname;

    }
    void display()
    {
        System.out.println("id: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
         System.out.println("dept: " + dept);
        System.out.println("scode: " + subjectcode);
        System.out.println("sname: " + subjectname);
    }
}
public class inheritance {
    public static void main(String args[])
    {
        teacher ob=new teacher(1,"ajmal",10000000,"MCA",103,"os");
        ob.display();
        
    }

    
}
