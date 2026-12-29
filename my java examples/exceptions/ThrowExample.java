

/*THROW Keyword in Java
Definition
throw is a keyword in Java which is used to explicitly throw an exception from a method 
or a block of code. Normally, Java automatically generates exceptions when an error 
occurs during program execution. But sometimes, the programmer needs to check specific
 conditions and generate exceptions based on those conditions. In that situation, 
 we use the throw keyword.

The throw keyword allows the programmer to create an exception object and send it to 
the Java exception-handling mechanism. We can use throw with both predefined exceptions
 and user-defined exceptions. It is mainly useful for validating user input and 
 checking whether the given data satisfies the required conditions.

For example, if a user enters an age below 18, an invalid amount, or marks below zero,
 the programmer can check that condition and throw an exception.

When the throw statement executes, the normal execution of that block stops, and Java 
searches for a suitable catch block to handle the exception.

If a matching catch block is available in the same method, the exception is handled 
there. If a suitable catch block is not available in the current method, the exception
 is passed to the calling method. This process is called Exception Propagation.

If Java finds a suitable catch block in the calling method, that block handles the
 exception. If no suitable catch block is found anywhere, the program terminates with 
 an uncaught exception.

In simple words, the throw keyword gives the programmer control to generate an
 exception whenever a particular condition is not satisfied. 
 this progrmmes prpagtes exception  to the calling methodbecause thre is no suitable 
 catch block in the same method thats why it will propagte methos to the callin method */

/* 
import java.util.*;

class ThrowExample
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your age:");
        int age = sc.nextInt();

        try
        {
            if(age < 18)
            {
                throw new ArithmeticException("Not eligible");
            }

            System.out.println("You are eligible");
        }
        catch(ArithmeticException e)
        {
            System.out.println(e.getMessage());
        }

        System.out.println("Program completed");
    }
}
    */
   /*  this program will not propagate exception to the calling method because there is a 
    suitable catch block in the same method.*/
   import java.util.*;

class ThrowExample
{
    static void checkAge(int age)
    {
        try
        {
            if(age < 18)
            {
                throw new ArithmeticException("Not eligible");
            }

            System.out.println("You are eligible");
        }
        catch(ArithmeticException e)
        {
            System.out.println(e.getMessage());
        }
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your age:");
        int age = sc.nextInt();

        checkAge(age);

        System.out.println("Program completed");
    }
}
