import java.util.*;
public class recfor
{
public static void main(String[] args)
{
Scanner sc= new Scanner(System.in);
for(int i=1; i<=3; i++)
{
System.out.println("Enter the length of rectangle");
int l=sc.nextInt();
System.out.println("Enter the breadth of rectangle");
int b=sc.nextInt();
int peri=2*(l+b);
int area=(l*b);
System.out.println("Perimeter="+peri);
System.out.println("Area="+area);
}
}
}


