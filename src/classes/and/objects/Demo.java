package classes.and.objects;

public class Demo {

    public int aaa = 100; // non-static variable - This requires object
    public static int bbb = 200; // static variable  - This does not requires object

    public void demo1() {
        aaa = 300;    // I can update the  static variable  in non static method -  Here we can access the both static and non static variable with Object
        bbb = 400;
        System.out.println("non-static method demo1 - inside Demo class");
    }

    public static void demo2() {
       // aaa = 400;    but in static method cannot update the non static variable - Here to access non static variable have to create the Object so only
        bbb = 500;
        System.out.println("static method demo2 - inside Demo class");
    }

}
