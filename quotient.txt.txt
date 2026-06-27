import java.util.*;
public class quotient
{
public static void main(String[] args)
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter the dividend");
int div=sc.nextInt();
System.out.println("Enter the divisor");
int d=sc.nextInt();
int q=div/d;
int rem=div%d;
System.out.println("Quotient="+q);
System.out.println("Remainder="+rem);
}
}
 