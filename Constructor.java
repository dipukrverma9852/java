class Dipua
{
int x,y;
Dipua()
{
}
Dipua(int p , int q)
{
x=p;
y=q;
}
Dipua(int s)
{
}
}
class Constructor
{
public static void main(String []args)
{
Dipua d=new Dipua();
Dipua d1=new Dipua(3,6);
Dipua d2=new Dipua(3);
System.out.println(d1.x);
}
}