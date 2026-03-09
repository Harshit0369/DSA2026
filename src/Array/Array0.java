package Array;
import java.util.*;
public class Array0 {
    public static void main(String[] args) {
  int arr[]={2,-5,1,7,-3,4,-6};    // kadane's algorithm
  int Csum=0;
  int max=Integer.MIN_VALUE;
  for(int i=0;i<arr.length;i++){
      Csum=arr[i]+Csum;
      if(Csum>max){
          max=Csum;
      }
      if(Csum<0){
          Csum=0;
      }
  }
        System.out.println(max);

    }
 }