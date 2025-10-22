import java.util.Scanner;
/**
 * ValidDate does the following:
 * 1) Takes a date in MM/DD/YYYY format from the user.
 * 2) Determines if the provided date exists or will exist based on the month number, day count, and number of days in February. 
 * 3) Returns the date to the user and says whether or not it is a valid date. If it is not, it explains the reason. 
 * @author Callahan Armstrong, carmstrong002@student.sdccd.edu 
 * @version v1.0
 * @since 10/7/2025
 */
public class ValidDate
{
    public static void main (String[] args){
        int month, day, year;
        String temp, output; 
        Scanner keyboard = new Scanner(System.in);
        keyboard.useDelimiter("/");
        System.out.print("Enter a date in MM/DD/YYYY format: ");
        month = keyboard.nextInt();
        day = keyboard.nextInt();
        temp = keyboard.nextLine().substring(1);
        year = Integer.parseInt(temp);
        
        boolean isValid = false;
        output = "";
        if(day < 1)
        {
            output = "Cannot have less than 1 day in any month.";
        }
        else if (day > 31)
        {
            output = "Cannot have more than 31 days in any month.";
        }
        else
        {
            switch(month)
            {
                case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                    isValid = true;
                    break;
                case 4: case 6: case 9: case 11:
                    if(day <= 30)
                    {
                        isValid = true;
                    }
                    else
                    {
                        output = "Cannot have 31 days in this month.";
                    }
                    break;
                case 2:
                    boolean isLeapYear = false;
                    if(year%400==0 || (year%4==0 && !(year%100==0)))
                    {
                        isLeapYear = true;
                    }
                    if(isLeapYear)
                    {
                        if(day <= 29)
                        {
                            isValid = true;
                        }
                        else
                        {
                            output = "February cannot have 30 or more days in a leap year.";
                        }
                    }
                    else
                    {
                        if(day <= 28)
                        {
                            isValid = true;
                        }
                        else
                        {
                            output = "February cannot have 29 or more days in a non-leap year.";
                        }
                    }
                    break;
                default:
                    output = "Months must be from 1 through 12.";
            }
        }
        if(isValid)
        {
            System.out.println(month + "/" + day + "/" + year + " is a valid date.");
        }
        else 
        {
            System.out.println(month + "/" + day + "/" + year + " is not a valid date. " + output);
        }
    }
}