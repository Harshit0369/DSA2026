package Array;

public class Array2 {
    public static void main(String[] args) {
       int arr[]={2,2,2,3,4,4,7,7,7,8,8,8};
       int j=0;
       for(int i=0;i<arr.length-1;i++) {
           if (arr[i] != arr[i + 1]) {
               arr[j] = arr[i];
               j++;
           }
       }
       arr[j]=arr[arr.length-1];
       j++;
        for(int i = 0; i < j; i++) {
            System.out.println(arr[i]);

       }
    }}
