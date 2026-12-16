package encapsulation.example;

public class MainEncapsulationClass {
    public static void main(String[] args) {
        Teacher teacher = new Teacher();
        teacher.setId(101);
        teacher.setName("Karishma");
        teacher.setEmail("abc@gmail.com");
        teacher.setQualification("MCA");
        teacher.setSalary(40000.00);
        System.out.println("teacher1 is : " + teacher);


        System.out.println("teacher id is : " + teacher.getId());
        System.out.println("teacher name is : " + teacher.getName());
        System.out.println("teacher email is : " + teacher.getEmail());
        System.out.println("teacher grade is : " + teacher.getQualification());
        System.out.println("teacher salary is : " + teacher.getSalary());


    }
}
