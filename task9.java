
/**
 * Write a description of class task9 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class task9
{
     public class Task8 {
     public static void main(String[] args) {
         Scanner scanner = new Scanner(System.in);
         int sum = 0;
         int number;
         do { 
             System.out.print("Enter a number (0 to stop): ");
             number= scanner.nextInt();
             sum+= number;
            }while (number !=0);
            System.out.println("Sum: " + sum);
        }
    }
}
         