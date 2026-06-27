import java.util.*;
public class sifor
{
public static void main(String[] args)
{
Scanner sc= new Scanner(System.in);
for(int i=3; i<=3; i++)
{
System.out.println("Enter the principle");
int p=sc.nextInt();
System.out.println("Enter the rate");
double r=sc.nextInt();
System.out.println("Enter the time");
int t= sc.nextInt();
double si=(p*r*t)/100;
System.out.println("Simple Interest="+si);
}
}
}