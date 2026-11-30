import java.util.Scanner;
class p13
{
public static void main(String [] args)
{
 Scanner sc=new Scanner(System.in);
 String name;
 int age;
 System.out.print("Enter your Name = ");
 name=sc.nextLine();
 System.out.print("Enter your Age = ");
 age=sc.nextInt();
 System.out.println("Your name is "+name+" and age is ="+age);
}
}