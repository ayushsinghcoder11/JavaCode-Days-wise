class student
{
   int marks=100; // Instance Variable
   static int math=80; // static variable

   void display()
  {
   System.out.println(marks);
   System.out.println(math);
  }

}
class p3
{
 public static void main(String [] args)
 {
    student std=new student();
     std.display();
 }
}