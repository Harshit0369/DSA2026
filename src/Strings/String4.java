package Strings;
public class String4 {
    public static void main(String[] args) {
        String str=" java is a programming language  ";
        int count=0;
        for(int i=0;i<str.length()-1;i++){
            if(str.charAt(i)!=' '){
            count++;
        }}
        System.out.println("the number of characters in a string is :"+ count );
    }
}
