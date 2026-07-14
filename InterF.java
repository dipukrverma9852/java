interface i1
{
int x=5;
void f1();
static void f2()
{
System.out.println(x);
}
}
interface i2 extends i1
{
int y=4;
void f3();
}
class c1 implements i2
{
public void f1()
{

}
public void f3()
{

}
}
class InterF
{
public static void main(String []args)
{
c1 c=new c1();
System.out.println(c1.x);
//i1.f2(); 
}
}