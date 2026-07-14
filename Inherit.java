class Dipu
{
int x,y;
Dipu()
{
System.out.println("parent constructor");
}
void f1()
{
System.out.println("parent class 1");
}
void f2()
{
System.out.println("parent class 2");
}
}
class Dipua extends Dipu
{
int z;
Dipua()
{
System.out.println("child constructor");
}
void f3()
{
System.out.println("child class ");
}
}
class Inherit
{
public static void main(String []args)
{
Dipua d=new Dipua();
d.f1();
d.f2();
d.f3();
}
}