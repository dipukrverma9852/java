abstract class Dipu
{
int x, y;
dipu()
{
System.out.println("parent class constructor");
}
void f1()
{
x=4;
y=6;
}
abstract void f2();
}
class Dipuc extends Dipu
{
int z;
dipuc()
{
System.out.println("child class constructor");
}
void f3()
{
z=9;
}
}
class Abs
{
public static void main(String []args)
{
Dipuc c=new Dipuc();
}
}