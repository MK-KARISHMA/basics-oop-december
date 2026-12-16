package classes.and.objects;

public class MainClass {
    public static void main(String[] args) {

        System.out.println("Hello all, welcome to spring1 module");

        // Default Constructor
        Student student1 = new Student();

        System.out.println("Student1 before assigning the values : " + student1);

        student1.id = 101;
        student1.name = "Karishma";
        student1.dob = "13-06-1998";
        student1.email = "abc@gmail.com";
        student1.grade = "A";

        System.out.println("Student1 after assigning the values : " + student1);

        //Parametarized Constructor
        Student student2 = new Student(102, "Mahi", "03-04-2015", "xyz@gmail.com", "A+");

        System.out.println("Student2 After assigning the values : " + student2);

        // static examples
        Demo d1 = new Demo();
        System.out.println(d1.aaa);
        System.out.println(d1.bbb);
        d1.demo1();
        Demo.demo2();

        // final example
        int abc = 300;
        final int pqr = 600;

        System.out.println("abc and pqr is : " + abc + "---" + pqr);

        abc = 400;
        //pqr =700;  it will give an error - so it will be constant - once we declare an final variable with that only have to only initialize the variable



    }
}
