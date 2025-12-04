
/**
 * Write a description of class task8 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class task7
{   
     public class Task6 {
     public static void main(String[] args) {
         int[] arr = {10, 15, 20, 25, 30};
        int sumOdd = 0;
         int countOdd = 0;
 
         for (int n : arr) {
             if (n % 2 != 0) {
                 sumOdd += n;
                 countOdd++;
             }
         }
 
         double avgOdd = countOdd > 0 ? (double) sumOdd / countOdd : 0;
         System.out.println("Average of odd numbers: " + avgOdd);
     }
}
       }
