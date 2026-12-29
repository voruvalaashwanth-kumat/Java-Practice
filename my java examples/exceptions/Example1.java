import java.util.*;
class Example1{
    public static void main(String args[]){
        try{
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter first number");
    int a=sc.nextInt();
    System.out.println("Enter second number");
    int b=sc.nextInt();
    int c=a/b;
    System.out.println("Answer = "+c);
    
        }
        catch(ArithmeticException e){
            System.out.println("Cannot divide by zero");
        }
        catch(InputMismatchException e){
            System.err.println("Please enter numbers only");
        }
        finally{
            System.out.println("Finally block executed");
        }
        System.out.println("Program completed");



    }
}