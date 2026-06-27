import java.util.*;
public class Z
{
static int a=10;
void fun()
{
int b=10;
System.out.println(a+" "+b);
a++;
b++;
}
public static void main(String[] args)
{
Z ref= new Z();
ref.fun();
ref.fun();
}
}