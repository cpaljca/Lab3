import java.util.Scanner;
/**
 * Sorting does the following:
 * 1) Takes three numbers from the user.
 * 2) Sorts the numbers from low to high by using a nested if-else statement.
 * 3) Returns the numbers back to the user from low to high.
 * @author Callahan Armstrong, carmstrong002@student.sdccd.edu 
 * @version v1.0
 * @since 10/7/2025
 */
public class Sorting{
    public static void main (String[] args){
        int n1, n2, n3, min, mid, max;
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter a number: ");
        n1 = keyboard.nextInt();
        System.out.print("Enter a second number: ");
        n2 = keyboard.nextInt();
        System.out.print("Enter a third number: ");
        n3 = keyboard.nextInt();
        if ((n1 <= n2) && (n1 <= n3))
        {
            min = n1;
            if (n2 <= n3)
            {
               mid = n2;
               max = n3;
            }
            else
            {
               max = n2;
               mid = n3;
            }
        }
        else if ((n2 <= n1) && (n2 <= n3))
        {
            min = n2;
            if (n1 <= n3)
            {
                mid = n1;
                max = n3;
            }
            else 
            {
                max = n1;
                mid = n3;
            }
        }
        else
        {
           min = n3;
           if (n1 <= n2)
           {
               mid = n1;
               max = n2;
           }
           else
           {
               max = n1;
               mid = n2;
           }
        }
        System.out.println("The inputs sorted from smallest to largest are: " + min + ", " + mid + ", then " + max + ".");
    }
}
    