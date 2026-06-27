import java.util.*;
public class prime
{
public static void main(String[] args)
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter the number");
int n=sc.nextInt();
int i,count=0;
for( i=2;i<n;i++)
{
if(n%i==0)
{
count++;
break;
}
}
if(count==0)
System.out.println("It is a prime number");
else
System.out.println("It is not a prime number");
}
}