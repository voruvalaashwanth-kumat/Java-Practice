import java.util.*;
public class SmartDopingCalculator {
    public static void main(String[]args)
    {
      Scanner sc=new Scanner(System.in);
      try{
        System.out.println("Enter impurity valence electrons:");
        int impurityValence = sc.nextInt();
         if(impurityValence<0)
            {
                throw new IllegalArgumentException("Negative values are not allowed");
            }
            else if(impurityValence==3)
            {
                System.out.println("Material belongs to P-type category.");
                System.out.println("majority carriers are holes");
                System.out.println("minority carriers are electrons");
            }
            else if(impurityValence==5)
            {
                System.out.println("Material belongs to N-type category.");
                System.out.println(" majority carriers are electrons");
                System.out.println("minority carriers are holes");
            }
            else if(impurityValence == 4)
{
    System.out.println("Material is intrinsic.");
}
else
{
    System.out.println("Invalid impurity valence.");
}

         
      }
      catch(InputMismatchException e)
      {
        System.out.println("Invalid input. Please enter a valid integer.");
      }
      catch(IllegalArgumentException e)
      {
        System.out.println(e.getMessage());
      }
      finally
      {
        sc.close();
      }
    }
    
}
