import java.util.Scanner;
/**
 * ProgChall1 does the following:
 * 1) Takes a number from the user.
 * 2) If the number is from 1 through 3, the user will receive the number 
 * converted to Roman numerals. If the number is outside of this range, 
 * the user will receive a message that their entered number is not valid and must be a number from 1 through 3. 
 * @author Callahan Armstrong, carmstrong002@student.sdccd.edu 
 * @version v1.0
 * @since 10/5/2025
 */
public class ProgChall1 {
    public static void main (String[] args){
        int number;
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter a number 1 through 3: ");
        number = keyboard.nextInt();
        switch(number)
        {
            case 1:
                System.out.println(number + " converted to Roman numerals is I.");
                break;
            case 2:
                System.out.println(number + " converted to Roman numerals is II.");
                break;
            case 3:
                System.out.println(number + " converted to Roman numerals is III."); 
                break;
            default:
                System.out.println(number + " is not a valid number. Must be a number from 1 through 3.");
                break;
        }
    }
}