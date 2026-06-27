import java.util.*;
public class divby7
{
public static void main(String[] args)
{
Scanner sc= new Scanner(System.in);
int i=100;
do
{
if(i%7==0)
System.out.println(i);
i++;
}
while(i<=200);
}
}