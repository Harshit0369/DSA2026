package Strings;
public class String7 {  // reverse a vowel
    public static void main(String[] args) {
       System.out.println( ReverseVowel("hello"));  //holle
    }
    public static String ReverseVowel (String s){
        char ch[]= s.toCharArray();
        int start=0;
        int end=s.length()-1;
        while(start<end){
            if(!isVowel(ch[start])){
               start++;
            }
            else if(!isVowel(ch[end])){
               end--;
            }
            else{
                char temp= ch[start];
                ch[start]=ch[end];
                ch[end]= temp;
                start++;
                end--;

            }
        }
        return String.valueOf(ch);
    }
        public static boolean isVowel(char ch){
            if(ch=='a'|| ch=='e'||ch=='i'||ch=='o'||ch=='u' ){
                return true;
            }
            return false;
        }
    }

