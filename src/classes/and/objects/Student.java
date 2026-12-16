package classes.and.objects;

public class Student {
    public int id;
    public String name;
    public String dob;
    public String email;
    public String grade;

    public Student () {
    }

    public Student(int id, String name, String dob, String email, String grade) {
        this.id = id;
        this.name = name;
        this.dob = dob;
        this.email = email;
        this.grade = grade;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id : " + id +
                ", name : '" + name + '\'' +
                ", dob : '" + dob + '\'' +
                ", email : '" + email + '\'' +
                ", grade : '" + grade + '\'' +
                '}';
    }
}
