import java.util.*;
public class perimeterrecin
{
public static void main(String[] args)
{
Scanner sc= new Scanner(System.in);
System.out.println("Enter the length of rectangle");
int a= sc.nextInt();
System.out.println("Enter the breadth of rectangle");
int b= sc.nextInt();
int peri= 2*(a+b);
System.out.println(peri);
}
}