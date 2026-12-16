package interfaces.example;

public class SampleInterfaceClass implements SampleInterface, DemoInterface{

    @Override
    public void general() {
        System.out.println("General method");
    }

    @Override
    public void sample1(){
        System.out.println("a is : " + SampleInterface.a);
        System.out.println("b is : " + SampleInterface.b);
        System.out.println("c is : " + SampleInterface.c);
        System.out.println("d is : " + SampleInterface.d);
        System.out.println("e is : " + SampleInterface.e);

        System.out.println("Sample1 implementation inside sample child class");
    }
    @Override
    public void sample2(){
        System.out.println("Sample2 implementation inside sample child class");
    }
    @Override
    public void sample3(){
        System.out.println("Sample3 implementation inside sample child class");
    }
}
