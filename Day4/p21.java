import java.util.Scanner;
class p21
{
public static void main(String [] args)
{
 Scanner sc=new Scanner(System.in);
 int i;
 System.out.print("Enter the number =");
 i=sc.nextInt();
 while(i!=0)
 {
  System.out.println(i);
  System.out.print("Enter the number =");
  i=sc.nextInt();
 }  
 System.out.print("Loop Ended.");
}
}