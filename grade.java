import java.util.*;
public class grade
{
public static void main(String[] args)
{
Scanner sc= new Scanner(System.in);
System.out.println("Press A for Excellent");
System.out.println("Press B for Well Done");
System.out.println("Press C for You Passed");
System.out.println("Press D for Better Try Again");
System.out.println("Press E for Poor Performance");
System.out.println("Enter your grade");
String grade= sc.nextLine();
switch(grade)
{ 
case "A": 
System.out.println("Excellent");
break;
case "B":
System.out.println("Well Done");
break;
case "C":
System.out.println("You Passed");
break;
case "D":
System.out.println("Better Try Again");
break;
case "E":
System.out.println("Poor Performance");
break;
default:
System.out.println("Invalid Grade");
}
}
}