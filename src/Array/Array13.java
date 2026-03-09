package Array;
import java.util.*;
public class Array13 {
    public static void main(String[] args) {
        int arr[]={1,1,4,5,2,3,4,2,5};   // unique element by using XOR
        int result=arr[0];
        for(int i=1;i<arr.length;i++){
        result=result^arr[i];
    }
        System.out.println(result);
}}
