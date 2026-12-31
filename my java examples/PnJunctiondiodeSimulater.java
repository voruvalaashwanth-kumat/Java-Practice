import java.util.Scanner;
import java.util.InputMismatchException;

class Diode
{
    void checkDiode(int choice, double voltage)
    {
        if(voltage < 0)
        {
            throw new IllegalArgumentException("Negative voltage is not allowed.");
        }

        if(choice == 1)
        {
            System.out.println("Forward Bias Detected");

            if(voltage > 0)
            {
                System.out.println("Diode is ON");
                System.out.println("Current can flow.");
            }
            else
            {
                System.out.println("Diode is OFF");
            }
        }
        else if(choice == 2)
        {
            System.out.println("Reverse Bias Detected");
            System.out.println("Diode is OFF");
            System.out.println("Current cannot flow.");
        }
        else
        {
            System.out.println("Invalid Bias Selection");
        }
    }
}

public class PnJunctiondiodeSimulater
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        Diode d = new Diode();

        try
        {
            System.out.println("Select Bias Type:");
            System.out.println("1. Forward Bias");
            System.out.println("2. Reverse Bias");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            System.out.print("Enter voltage: ");
            double voltage = sc.nextDouble();

            d.checkDiode(choice, voltage);
        }
        catch(InputMismatchException e)
        {
            System.out.println("Invalid input. Enter numeric values only.");
        }
        catch(IllegalArgumentException e)
        {
            System.out.println("Error: " + e.getMessage());
        }
        finally
        {
            sc.close();
            System.out.println("Program execution completed.");
        }
    }
}