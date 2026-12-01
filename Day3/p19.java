/*
leap year:-  Every Fourth year
*/
import java.util.Scanner;
class p19
{
public static void main(String [] args)
{
 Scanner sc=new Scanner(System.in);
 int year;
 System.out.print("Enter the year number = ");
 year=sc.nextInt();
 if((year%4==0 && year%100!=0)||year%400==0)
{
System.out.println("This is a leap Year.");
}
else
{
System.out.println("This is not a leap Year.");

}
 
}
}