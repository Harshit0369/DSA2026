package Array;
import java.util.*;
public class Array12 {
    public static void main(String[] args) {
        int arr[]={2,3,1,3,2,4,1};    // unique element
        for(int i=0;i<arr.length-1;i++){
            int count=0;
            for(int j=0;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    count++;
                }
            }
            if(count==1){
                System.out.println(arr[i]);
                break;
            }
        }
    }
}
