import java.util.*;
public class division
{
public static void main(String[] args)
{
Scanner sc= new Scanner(System.in);
System.out.println("Enter the marks of 1st sub");
int m1=sc.nextInt();
System.out.println("Enter the marks of 2nd sub");
int m2=sc.nextInt();
System.out.println("Enter the marks of 3rd sub");
int m3=sc.nextInt();
System.out.println("Enter the marks of 4th sub");
int m4=sc.nextInt();
System.out.println("Enter the marks of 5th sub");
int m5=sc.nextInt();
int total=m1+m2+m3+m4+m5;
System.out.println("Total Marks="+total);
int per=total/5;
System.out.println("Percentage="+per);
if(per>=75)
{
System.out.println(" A DIVISION");
}
else if(per>=60)
{
System.out.println("B DIVISION");
}
else if(per>=45)
{
System.out.println("C DIVISION");
}
else
{
System.out.println("FAIL");
}
}
}

