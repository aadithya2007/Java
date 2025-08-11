class A{
    static Integer num1 = 10;
    Integer num2=69;
    static{
        System.out.println("Hi From Static Block");
    }
    public A(){
        System.out.println("Hai From Constructor A");
    }
    public static void methgod1(){
        System.out.println("from m1"+num1);
    }
    public  void methgod2(){
        System.out.println("from m2"+num1+""+num2);
    }

}

class B{
    public B()
    {
        System.out.println("Hi From Consructor B");
    }
    public static void display() {
        System.out.println("Hi From Display Method From B");
    }
}

public class StaticClassEg {
    public static void main(String[] args) {
        A.methgod1();
        System.out.println("Creating Object For A");
        A a = new A();
        a.methgod2();
        B.display();
    }
}