import java.util.Scanner;
class p15
{
public static void main(String [] agrs)
{
Scanner sc=new Scanner(System.in);
int age;
System.out.print("Enter your age = ");
age=sc.nextInt();
if(age>=18)
{
System.out.println("Your are Adult.");
}
else
{
System.out.println("Your are Younger.");
}
}
}