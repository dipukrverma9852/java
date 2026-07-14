class CLA
{
  public static void main(String[]args)
  {
    int i,s=0;
    for(i=0;i<args.length;i++)
    {
      System.out.println(args[i]);
      s=s+Integer.parseInt(ars[i]);
      //System.out.println(s);
    }
    System.out.println("Average is ="+s/args.length);
    /*System.out.println(args[0]);
    System.out.println(args[1]);
    System.out.println(args[2]);
    System.out.println(args[3]);*/
  }
}
