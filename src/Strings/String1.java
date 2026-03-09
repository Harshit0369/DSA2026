package Strings;
public class String1 {
    // Reverse the String and palindrome also
    public static void main(String[] args) {
            String s= "Peep";
            s=s.toLowerCase();
            String reverse="";
            for(int i=s.length()-1;i>=0;i--){
                reverse=reverse+s.charAt(i);
            }
            //System.out.println(reverse);
        if(s.equals(reverse)){
            System.out.println("Palindromme String");
        }
        else{
            System.out.println("Not a palindrome string ");
        }
        }
    }

