package Array;
import java.util.*;
public class Array7 {
    public static void main(String[] args) {
       int [] nums = {4,1,3,2,2,1,4};
       for(int i=0;i<nums.length-1;i++){
           for(int j=i+1;j<nums.length;j++){
               if(nums[i]==nums[j]){
                   nums[i]=nums[j]=-1;
                  }
               }
           }
        for(int i=0;i<nums.length-1;i++){
        if(nums[i]>0){
        System.out.println(nums[i]);
    }}
}}
