import java.util.*;
public class PtypeNtypeClassify {
    public static void main(String[]args)
    {
      Scanner sc=new Scanner(System.in);
      System.out.println("enter the number of electrons");
      int electrons = sc.nextInt();
      System.out.println("enter the number of holes");
        int holes = sc.nextInt();
        if(electrons<0 || holes<0)
        {
            System.out.println("Invalid input");
        }
        else if(electrons>holes)
        {
            System.out.println("Material belongs to N-type category.");
            System.out.println(" majority carriers are electrons");
            System.out.println("minority carriers are holes");
        }
        else if(holes>electrons)
        {
            System.out.println("Material belongs to P-type category.");
            System.out.println("majority carriers are holes");
            System.out.println("minority carriers are electrons");
        }
        else
        {
            System.out.println("Material is intrinsic.");
        }
    }

    
}
