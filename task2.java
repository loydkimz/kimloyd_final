
/**
 * Write a description of class task2 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class task2
{
     public class Task {
     public static void main(String[] args) {
         int[] arr = {1, 7, 3, 7, 5, 7, 2,7,7,7,7,7,7,7,7, 7, 9, 10};
         int count = 0;
         for (int n : arr) {
             if (n == 7) count++;
         }
         System.out.println("Number 7 appears " + count + " times.");
  }
 }
    }
