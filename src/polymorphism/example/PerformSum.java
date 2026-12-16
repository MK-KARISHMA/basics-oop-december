package polymorphism.example;

public class PerformSum {
    public void sum(int a, int b) {
        System.out.println("sum of two int nos is : " +  (a+b));
    }

    public void sum(int a, int b, int c) {
        System.out.println("sum of three int nos is : " +  (a+b+c));
    }

    public void sum(int a, int b, int c, int d) {
        System.out.println("sum of four int nos is : " +  (a+b+c+d));
    }

    public void sum(float a, int b) {
        System.out.println("sum of one float and one int nos is : " +  (a+b));
    }

    // So here we can have any combination of parameters with same method name is called Method overLoading.
}
