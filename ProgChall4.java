import java.util.Scanner;
/**
 * ProgChall4 does the following:
 * 1) Takes three different exam grades fromt the user. 
 * 2) Computes the average of the three exam grades and returns it to the user.
 * 3) Using the average, it determines which letter grade the student has earned in the course. 
 * @author Callahan Armstrong, carmstrong002@student.sdccd.edu 
 * @version v1.0
 * @since 10/6/2025
 */
public class ProgChall4 {
    public static void main (String[] args){
        int exam1, exam2, exam3; 
        double avg;
        char grade;
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter Exam 1 score: ");
        exam1 = keyboard.nextInt();
        System.out.print("Enter Exam 2 score: ");
        exam2 = keyboard.nextInt();
        System.out.print("Enter Exam 3 score: ");
        exam3 = keyboard.nextInt();
        avg = (exam1+exam2+exam3)/3.0;
        if (avg < 60)
           grade = 'F';
        else if (avg < 70)
           grade = 'D';
        else if (avg < 80)
           grade = 'C';
        else if (avg < 90)
           grade = 'B';
        else 
           grade = 'A';
        System.out.printf("With an avg score of %.1f \nYour grade is: %c\n", avg, grade);
    }
}