
class Ram {

    static void dipu1() {
        System.out.println("R. Dipu singh kushwaha");
    }

    static void dipu2() {
        System.out.println("R1. Dipu singh kushwaha");
    }
}

class Dipu {

    static void dipu1() {
        System.out.println("1. Dipu singh kushwaha");
    }

    static void dipu2() {
        System.out.println("2. Dipu singh kushwaha");
    }

    public static void main(String[] args) {
        System.out.println("hello");
        System.out.println("Dipu singh kushwaha");
        dipu1();//static method call by method name in same class
        dipu2();
        Ram.dipu1();//static method call by class name in other class
        Ram.dipu2();
        Ram d=new Ram(); //object declaretion
        d.dipu1();
        d.dipu2();
        Object o=new Object();//object declaretion
        o.display();
        o.x=50;
        o.y=60;
         System.out.println(o.x);
        System.out.println(o.y);
        o.display();
        o.input();
        o.display();
        o.set(100, 200);
        o.display();    


    }
}
class Object
{
    int x;//instance(object) member variable
    int y;//instance(object) member variable
    void set(int a,int b)//instance(object) member method(function)
    {
        x=a;
        y=b;
    }
    void input()//instance(object) member method(function)
    {
        x=10;
        y=20;
    }
    void display()//instance(object) member method(function)
    {
        System.out.println("x="+x);
        System.out.println("y="+y);
    }   


}
