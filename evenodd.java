import java.util.*;
public class evenodd
{
  public static void main(String[] args)
  {
    Scanner Sc=new Scanner(System.in);
    System.out.println("Enter the number");
    int no= Sc.nextInt();
    if(no%2==0)
    {
      System.out.println("It is an even number");
    }
    else
    {
      System.out.println("It is an odd number");
    }
   }
}