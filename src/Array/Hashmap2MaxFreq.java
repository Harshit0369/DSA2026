package Array;
import java.util.*;
public class Hashmap2MaxFreq {
    public static void main(String[] args) {
        int arr[]={1,4,2,5,1,4,4,4,6,4,4,4};
        HashMap<Integer,Integer> freq= new HashMap<>();
        for(int element : arr){
            if(!freq.containsKey(element)){
                freq.put(element,1);
            }
            else{
                freq.put(element,freq.get(element)+1);
            }
        }
        System.out.println("Frequency Map");
        System.out.println(freq.entrySet());
        int maxFreq=0;
        int ansKey=-1;
//        for(var element: freq.entrySet()){
//            if(element.getValue()>maxFreq){
//                maxFreq=element.getValue();
//                ansKey=element.getKey();
//            }
//        }
        for(var key:freq.keySet()){
            if(freq.get(key)>maxFreq){
                maxFreq=freq.get(key);
                ansKey=key;
            }
        }
        System.out.printf("%d has max frequency  and it occurs %d times",ansKey,maxFreq);

    }
}
