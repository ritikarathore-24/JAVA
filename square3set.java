import java.util.*;
public class square3set
{
public static void main(String[] args)
{
Scanner sc= new Scanner(System.in);
for(int i=1; i<=3; i++)
{
System.out.println("Enter the side of square");
int s=sc.nextInt();
int peri=4*s;
int area=s*s;
System.out.println("Perimeter ="+peri);
System.out.println("Area="+area);
}
}
}