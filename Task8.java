import java.util.Scanner;
public class Task8 {
    public static void main(String[] args) {
        int[] arrA = {-1, 2, 3, 4, 5,};
        int[] arrB = new int [arrA.length];
        for (int i = 0; i < arrA.length; i++) {
            arrB[1] = arrA[1];  
          }
         for (int num : arrB) {
           System.out.println(num+"");  
        } 
        System.out.println();
    }
}