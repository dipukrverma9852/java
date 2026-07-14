class Wrap
{
  public static void main(String []args) 
  {
    int x=Integer.parseInt("123");
    System.out.println(x);
    Integer x1=Integer.valueOf("11101",2);
    int y=x1.intValue();
    System.out.println(x);
    System.out.println(y);
    Double z=Double.valueOf("11101");
    double c=z.doubleValue();
    System.out.println(c);
  }
}