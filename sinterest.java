import java.util.*;
public class sinterest
{
public static void main(String[] args)
{
Scanner sc= new Scanner(System.in);
System.out.println("Enter the principle");
int p= sc.nextInt();
System.out.println("Enter the rate");
double r= sc.nextDouble();
System.out.println("Enter the time");
int t= sc.nextInt();
double si=(p*r*t)/100;
System.out.println(si);
}
}