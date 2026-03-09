package Array;
import java.sql.SQLOutput;
import java.util.*;
public class Array1 {
    public static void main(String[] args) {
        int[] arr = {4,8, 0, 1, 3, 0,5};
        int zero=0;
       for(int i=0;i<arr.length;i++){
           if(arr[i]!=0) {
               arr[zero] = arr[i];
               zero++;
              }
           }
           while(zero<arr.length){
               arr[zero]=0;
               zero++;
           }
          // System.out.println(Arrays.toString(arr));
        for(int i=0;i<arr.length;i++){
            System.out.print(" "+arr[i]);
        }
       }
    }

