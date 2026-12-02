/* WAP to take number as input and check their number is prime or not.*/
import java.util.Scanner;
class p24
{
public static void main(String [] agrs)
{
 Scanner sc=new Scanner(System.in);
  int n,i,fc=0;
  System.out.print("Enter the number = ");
  n=sc.nextInt();
  for(i=1;i<=n;i++)
  {
   if(n%i==0)
   {
    fc=fc+1;
   }
  }
   
  if(fc==2)
  {
   System.out.println("Number is prime.");
  }
  else
  {
   System.out.println("Number is not prime.");
  }
}
}