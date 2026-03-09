import java.util.*;
public class String5 {
    public static void main(String[] args) {
        String s ="abcabcbb";
        int start=0;
         int end =0;
         int max_length=0;
         List<Character> list = new ArrayList<>();
         while(end<s.length()){
             {
                 if(!list.contains(s.charAt(end))){
                     list.add(s.charAt(end));

                 }
             }
         }
    }
}
