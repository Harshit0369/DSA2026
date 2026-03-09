package Array;
import java.util.*;
public class Array5 {
    public static void main(String[] args) {
        int arr[]={62,48,82,100,34,112,65};    // by using sliding window find max of average
        int k=3;
        int windowsum=0;
        int max=0;
        for(int i=0;i<k;i++){
            windowsum=windowsum+arr[i];
        }
        max=windowsum;
        for(int i=1;i<=arr.length-k;i++){
            windowsum=windowsum-arr[i-1]+arr[i+k-1];
            if(windowsum>max){
                windowsum=max;
            }
        }
        System.out.println(max);
    }
}
