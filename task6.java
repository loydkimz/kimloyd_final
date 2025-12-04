
/**
 * Write a description of class task6 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class task6
{
   public class Task5 {
    public static void main(String[] args) {
         int[] arr = {10, 20, 25, 30, 40};
         int stopValue = 25;
 
         for (int n : arr) {
             if (n == stopValue) {
                 System.out.println("Found " + stopValue + ", stopping loop.");
                 break;
             }
             System.out.println(n);
         }
    }
}
    }
