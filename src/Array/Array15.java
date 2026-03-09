package Array;
import java.util.*;
public class Array15 {
    public static void main(String[] args) {
        int arr[] = {4, 8, 6, 30, 2, 1};
        int min = Integer.MAX_VALUE;
        int secondMin = Integer.MAX_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i]<min) {
               secondMin=min;
               min=arr[i];
            }

            // System.out.println(max);
          else  if (arr[i]!=min && arr[i]<secondMin){
                secondMin=arr[i];
            }
        }
        System.out.println("second minimmu is "+ secondMin);
    }
}