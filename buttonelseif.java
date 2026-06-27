import java.util.*;
public class buttonelseif
{
public static void main(String[] args)
{
Scanner sc= new Scanner(System.in);
System.out.println("Press the button");
int button= sc.nextInt();
if(button==1)
{
System.out.println("HELLOW");
}
else if(button==2)
{
System.out.println("NAMASTE");
}
else if(button==3)
{
System.out.println("BONJOUR");
}
else
{
System.out.println(" INVALID BUTTON");
}
}
}