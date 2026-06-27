import java.util.*;
public class buttonswitch
{
public static void main(String[] args)
{
Scanner sc= new Scanner(System.in);
System.out.println("Press the button");
int button = sc.nextInt();
Switch(button)
{
case1: System.out.println("HELLOW");
break;
case2: System.out.println("NAMASTE");
break;
case3: System.out.println("BONJOUR");
break;
default: System.out.println("INVALID BUTTON");
}
}
}