package Array;
import java.sql.SQLOutput;
import java.util.*;
public class Array6 {
    public static void main(String[] args) {
        int arr[]={2,-5,1,7,-3,4,-6};              // kadane's algorithm (maximum  sum of subarray)
        int cs=0;
        int max=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            cs=cs+arr[i];
            if(cs>max){
                max=cs;
            }
            if(cs<max){
                cs=0;
            }

        }
        System.out.println(max);



    }
}
