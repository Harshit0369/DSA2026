package Array;
import java.util.*;
public class Array10 {
    public static void main(String[] args) {
        int arr[]={0,1,1,0,0,0,1,1,0};  // {0,0,0,0,0,0,1,1,1,1}
        int zero=0;
        int one=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==0) {
                zero++;
            }
                else if(arr[i]==1){
                    one++;
                }
            }
        for(int i=0;i<zero;i++){
            System.out.print(0+ " ");
        }
        for(int i=0;i<one;i++){
            System.out.print(1+ " ");
        }

  }
    }
