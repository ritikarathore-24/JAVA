import java.util.*;
public class smaller3
{
public static void main(String[] args)
{
Scanner sc= new Scanner(System.in);
System.out.println("Enter the value of a");
int a=sc.nextInt();
System.out.println("Enter the value of b");
int b=sc.nextInt();
System.out.println("Enter the value of c");
int c=sc.nextInt();
if(a<b)
{
if(a<c)
{
System.out.println("a is smaller");
}
else
{
System.out.println("c is smaller");
}
}
else
{
if(b<c)
{
System.out.println("b is smaller");
}
else
{
System.out.println("c is smaller");
}
}
}
}