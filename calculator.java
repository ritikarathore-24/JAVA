import java.util.*;
public class calculator
{
public static void main(String[] args)
{
Scanner sc= new Scanner(System.in);
System.out.println("Enter the first number");
int n1= sc.nextInt();
System.out.println("Enter the second number");
int n2= sc.nextInt();
System.out.println("Press 1 for addition");
System.out.println("Press 2 for subtraction");
System.out.println("Press 3 for multiplication");
System.out.println("Press 4 for division");
System.out.println("Press 5 for remainder");
System.out.println("Choose the button");
int button= sc.nextInt();
switch(button)
{ 
case 1: 
int sum=n1+n2;
System.out.println("Addition="+sum);
break;
case 2:
int sub=n1-n2;
System.out.println("Subtraction="+sub);
break;
case 3:
int multi=n1*n2;
System.out.println("Multiplication="+multi);
break;
case 4:
int div=n1/n2;
System.out.println("Division="+div);
break;
case 5:
int rem=n1%n2;
System.out.println("Remainder="+rem);
break;
default:System.out.println("Invalid Button");
}
}
}