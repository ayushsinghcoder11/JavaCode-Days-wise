import java.util.Scanner;
class p17
{
public static void main(String [] agrs)
{
Scanner sc=new Scanner(System.in);
int a,b,c;
System.out.print("Enter first number = ");
a=sc.nextInt();
System.out.print("Enter second number = ");
b=sc.nextInt();
System.out.print("Enter third number = ");
c=sc.nextInt();
if(a>b && a>c)
{
System.out.println("A is Greatest.");
}
else if(b>a && b>c)
{
System.out.println("B is Greatest.");
}
else
{
System.out.println("C is Greatest.");
}
}
}
