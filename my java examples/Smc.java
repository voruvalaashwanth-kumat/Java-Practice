import java.util.Scanner;

class Smc
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter band gap: ");
        double bandGap = sc.nextDouble();

        if(bandGap < 0)
        {
            System.out.println("Invalid band gap");
        }
        else if(bandGap <= 1.5)
        {
            System.out.println("Material belongs to Semiconductor category.");
        }
        else
        {
            System.out.println("Material belongs to Insulator category.");
        }

        sc.close();
    }
}