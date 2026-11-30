/*
Write a Java program to convert given number of days to a measure of time given in years, weeks and days. For example 375 days is equal to 1 year 1 week and 3 days (ignore leap year).
*/
class p12
{
public static void main(String [] args)
{
 int days=375,year,week,day;
 year=days/365; // 1 
 week=(days%365)/7; // 1
 day =(days%365)%7;
 System.out.println(year+" year "+week+" week and "+day+" days");
}
}















