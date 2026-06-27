import java.util.*;
public class sq1to100
{
  public static void main(String[] args)
  {
    Scanner sc=new Scanner(System.in);
    int i=1;
    do
    { 
     double sq=Math.pow(i,2);
     System.out.println(i);
     System.out.println("Square="+sq);
     i++;
   }
   while(i<=100);
  }
}