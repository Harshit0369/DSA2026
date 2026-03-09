package Strings;

public class String2 {
    public static void main(String[] args) {
        String s ="Papaya is fruit";
        int count = 0;
        for(int i=s.length()-1;i>=0;i--){
        if(s.charAt(i)!=' '){
            count++;
        }
    else{
       break;
          }
        }
        System.out.println(count);
    }
}
