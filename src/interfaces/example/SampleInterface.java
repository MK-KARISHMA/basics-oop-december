package interfaces.example;

public interface SampleInterface {

    public int a = 100;     // public static final int a = 100;
    public static int b = 200; // public static final int b = 200;
    public final int c = 300; // public static final int c = 300;
    int d = 300; // public static final int d = 400;
    public static final int e = 500; // public static final int e = 500;

    public void sample1(); // public abstract void sample1();
    public abstract  void sample2(); // public abstract void sample2();
    void sample3(); // public abstract void sample3();

    public void general();

}
