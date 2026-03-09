package Array;
import java.util.*;
public class Array9 {
    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 5, 6};     ////  2,1,4,3,6,5
        for (int i = 0; i < arr.length - 1; i++) {
            if (i % 2 == 0) {
                int temp = arr[i];
                arr[i] = arr[i + 1];
                arr[i + 1] = temp;
            }}
            for (int k = 0; k< arr.length; k++) {
                System.out.print(arr[k]+" ");

        }
    }
}