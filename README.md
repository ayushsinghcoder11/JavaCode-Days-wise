Java :- Java is a high-level, object-oriented programming language. It is developed by Sir James Gosling in 1995.

JDK:- JKD stands for Java Development Kit. It is a software package which is essential
for java programming. It contains Java complier, JVM(Java Virtual Machine) and JRE
(Java Runtime Environment).

Java Compiler:- Java compiler is a type of translator which convert source code into bytecode. The extension of bytecode file is .class (dot_class).

JVM:- JVM stands for Java Virtual Machine. It is a type of translator which convert
bytecode into machine code. It is also verify bytecode for security purpose.
 

JRE:- JRE stands for Java Runtime Environment. Basically java program is executed in supervision of JRE.

class:- class is a blueprint of an object. Class is a collection of variables and methods. Class is created using 'class' keyword followed by class_name. The body of class enclosed within curly braces. Within braces we declare variables and methods.

public:-  public is a keyword which work as access modifier.

static:- static is a keyword which is a modifier. If we create method by using static keyword then that method can be call without creating object.

void:- void is a keyword, here this is work as return type.

main():- It is a pre-defined method.

String [] args:- This array is used to take input from command line.

System:- It is a class.

out:- It is an object of System class.

println():- It is a pre-defined method.

Datatype:- Datatype specify what kind of value a variable can be store.

Variable:- Variable is a value container. They create space in memory.

Operator:- An Operator is an special symbols that perform operation on one or two operands(variable).
 
1. Arithmetic Operator
	Arithmetic operator is used to perform mathematical calculation or operation.
	Symbol		Description
	 + 		 Addition
	 - 		 Subtraction
	 * 		 Multiplication
	 / 		 Division
	 %               Modulus (It collect Remainder)
2. Assignment Operator
	Assignment operator is used to assign value to a variable.
	   Symbol 		Description
	    =			Equals // it is used to assign value
	   +=			a+=b;  // a=a+b
	   -= 			a-=b;  // a=a-b
	   *=			a*=b;  // a=a*b;
  	   /=			a/=b;  // a=a/b;
	   %=			a%=b;  // a=a%b;

3. Relational Operator
	Relational Operator is used to compare two or more value or expression.
		Symbol		Description
		 == 		equals to
		 != 		Not equals to
		 >		Greater than
		 < 		less than
		 >= 		Greater than or equals to
		 <= 		less than or equals to
4. Logical Operator
	Logical Operator is used to combine two or more expression.
	  Symbol 		Description
	    &&(AND)		  Return 1 if both condition is true
	    ||(OR)		  Return 1 if one condition is true
  	    ! (NOT)		  Reverse result
5. Ternary Operator
	Ternary Operator is a alternative form of if else statement.
	It has three expression when expression one is true then expression two
	will be executed and if expression one is false then expression three will be 	executed.
	Syntax:-
		expression1(condition)? expression2 : expression3;

6. Bitwise Operator
	Bitwise operator is used to perform operation on binary representation value.
		Symbol		Description
		  & 		  And
		  |               Or
		  ^ 		  XOR
 		  ~		  Not
		  >>		  Right shift
		  <<              Left shift

7. Increment and Decrement Operator
    1. Increment Operator(++) is used to increase value by default 1.
	a. pre-increment (++a) : Increase value first then return
	b. post-increment(a++) : Return first then increase value
    2. Decrement Operator(--) is used to decrease value by default 1.
	a. pre-decrement (--a): Decrease value first then return
	b. post-decrement(a--): Return first then decrease value


1.Develop a Java program to find the volume and surface area of cuboid.
v=l*b*h;
sa=2*(l*b+b*h+h*l);
2. Develop a Java program to calculate simple interest.
3. Develop a Java program to find area and perimeter of circle.
4. Write a Java program to convert given number of days to a measure of time given in years, weeks and days. For example 375 days is equal to 1 year 1 week and 3 days (ignore leap year).

How to take input from user in a java?
Package:-
Package is a collection of classes,interfaces and sub-packages.
import java.util.Scanner;
The Scanner is a class available in java.util package. The Object of Scanner class is used take input form user.

How to create object in java program?
Syntax:-
	ClassName objectName=new ClassName();
	
	Ex:- Scanner sc=new Scanner();
new:- new is a keyword which is create object in a memory.
 
	char--> sc.next().charAt(0);
	int ---> sc.nextInt();
	String--> sc.nextLine();
        float---> sc.nextFloat();
	double--> sc.nextDouble();
        long---> sc.nextLong();

      int a=sc.nextInt();


Decision Control:-
 		Decision Control are used for decision making. If you want to execute block of code based on some condition, then you can use decision control.
In java there are following decision control:-
1. if statement
2. if-else statement
3. nested-if-else statement
4. ladder-else-if statement
5. switch statement

1. if statement :- if is a keyword which work as decision control. We attach a condition if keyword, and if given condition is true, then if block will be executed otherwise it do nothing.
Syntax:-
	if(condition)
 	{
	 // statements
	}

2. if-else statement:- if-else statement is a variation of an if statement.
We attach a condition with if keyword, and given condition is true, then if block of code will be executed otherwise else block of code will be executed.
Syntax:-
	if(condition)
	{
	 // if block of code
	}
	else
	{
	 // else block of code
	}

3. nested-if-else:- If you use if-else and construct inside if block or else block or both block then these are called nested-if-else statement.
Syntax:-
	if(condition)
	{
	 if(condition)
	 {}
	 else
	 {}
	}
	else
	{
	if(condition)
	 {}
	 else
	 {}
	}
4. ladder-else-if statement:- If you have many conditions and you want to execute code based on
those condition, then you can use ladder-else-if statement.
Syntax:-
	if(condition1)
 	{
 	 // statements
	}
	else if(condition2)
	{
	// statements
	}
 	...
	else
	{
	}
5. switch statement:- switch is a keyword which work as case control. It is used to create menu based program.
Syntax:-
	switch(condition) // char or int or string etc..
	{
	 case 1:
		// case1 statements
	 break;
	 case 2:
		// case2 statements
	  break;
	....
	case n:
		// case_n statement
	break;
	default:(optional)
		// default statement
	break;(optional)
	}
	
