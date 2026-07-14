class Dipu
{
int x,y;
void f1(int s , int d)
{
this.x=s;
this.y=d;
}
void display()
{
System.out.println(x);
System.out.println(y);
}
}
class Dipub extends Dipu
{
int x,y;
void f2(int x,int y)
{
super.x=x;
super.y=y;
}
void f3()
{
System.out.println(super.x);
System.out.println(this.x);
}
}
class This
{
public static void main(String []args)
{
Dipub b=new Dipub();
b.f2(3 ,7);
b.f3();
}
}