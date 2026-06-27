import java.util.*;
public class passfaillogical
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
if((m1>=33)&&(m2>=33)&&(m3>=33)&&(m4>=33)&&(m5>=33))
{
System.out.println("Student is Pass");
}
else
{
System.out.println("Student is Fail");
}
}
}