import java.util.Scanner;

abstract class Person{
    String name;
    String gender;
    String address;
    int age;

    Person(String name, String gender, String address,int age){
        this.name = name;
        this.gender = gender;
        this.address = address;
        this.age = age;
    }
    abstract void display();
}
class Employee extends Person{
    String Empid;
    String Ename;
    String Qualification;
    double salary;

    Employee(String name, String gender, String address,int age,String Empid, String Ename, String Qualification, double salary){
        super(name, gender, address,age);
        this.Empid = Empid;
        this.Ename = Ename;
        this.Qualification = Qualification;
        this.salary = salary;
    }
    @Override
    void display(){
        System.out.println("Name:" +name);
        System.out.println("Gender:" +gender);
        System.out.println("Address:" +address);
        System.out.println("Age:" +age);
        System.out.println("Employee ID:" +Empid);
        System.out.println("Employee Name:" +Ename);
        System.out.println("Qualification:" +Qualification);
        System.out.println("Salary:" +salary);
    }

}
class Teacher extends Employee{
    String Tid;
    String sub;
    String dep;

    static int count = 0;

    Teacher(String name, String gender, String address,int age,String Empid, String Ename, String Qualification, double salary, String Tid, String sub, String dep){
        super(name, gender, address, age,Empid, Ename, Qualification, salary);
        this.Tid = Tid;
        this.sub = sub;
        this.dep = dep;
    }
    @Override
    void display(){
        System.out.println("Teacher ID :" +Tid);
        System.out.println("Subject :" +sub);
        System.out.println("Department :" +dep);
}
    }
    
public class PersonDemo{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of Teachers:");
        int n = sc.nextInt();
        sc.nextLine();

        Teacher[] t = new Teacher[n];

        for(int i = 0; i < n; i++){
            System.out.println("Teachers " +(i+1));

            System.out.println("Name:");
            String name = sc.nextLine();
           

            System.out.println("Gender:");
            String gender = sc.nextLine();

            System.out.println("Address:");
            String address = sc.nextLine();

            System.out.println("Age:");
            int age = sc.nextInt();
            sc.nextLine();

            System.out.println("Empid:");
            String empId = sc.nextLine();

            System.out.println("Ename:");
            String ename = sc.nextLine();

            System.out.println("Qualification");
            String qualification = sc.nextLine();

            System.out.println("Salary:");
            double salary = sc.nextDouble();
            sc.nextLine();

            System.out.println("Teachers ID:");
            String tid = sc.nextLine();
            

            System.out.println("Subject:");
            String sub = sc.nextLine();

            System.out.println("Dep:");
            String dep = sc.nextLine();
        
            t[i] = new Teacher(name,gender,address,age,empId,ename,qualification,salary,tid,sub,dep);
        }
            System.out.println("----Teachers list-----");
            for(Teacher teacher : t ){
                Person p = teacher;
                p.display();

            }
            sc.close();

        }            

}