package Lessons.Method;

public class Method12 //overloaded methods
{
    public static void main (String [] args)
    {
        double result = max(25,26, 27);
        char result2 = max('s','n');
        System.out.println("max is = "+result);
        System.out.println("max is = "+result2);
    }
    public static double max(double a,double b)
    {
        if (a>b)
            return a;
        else
            return b;
    }
    public static int max(int a,int b)
    {
        if (a>b)
            return a;
        else
            return b;
    }
    public static char max(char a,char b) // will return character with higher askII value
    {
        return((a>b)? a:b);
    }
    public static double max(double a,double b,double c) // 3 parameters
    {
        return max(max(a,b),c); // calling previous method twice
    }
}

/*
Objectives:
    -Function overloading or Method overloading
    -Passing parameters from one method to another method

Function Overloading:
    1. Understanding signature of the method
        a. It is the parenthesis part after the name of the method
    2. Function overloading means: Same method name but different signatures.
        This is an important element of object oriented programming
        API has a lot of overloaded methods.
        Visit: Arrays class, Math class, String class

Passing parameter from one method to another method
    1. we have been passing parameters from one method to another method
        (for example: from calling statement in the main method to the max method).
    2. you must perform the following checks:
        a. Number of parameters
        b. Types of parameters
        c. Order of parameters
    3. There are two methods/techniques in java programming for passing
       parameters from one method to another.
        a. Passing parameters by value
        b. Passing parameters by reference

        - All primitive variables are passed by value in Java.
        - All Objects variables are passed by reference in Java.
        - Arrays are considered as Objects and therefore they are passed by reference.
            Contents of Arrays may be primitive data types or objects.
            Does not matter what content is, it is always passed by reference.

        - By Value means a photocopy
        - By Reference means sending the original value (memory address)
 */
