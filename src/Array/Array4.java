package Array;
import java.awt.*;
import java.util.*;
public class Array4 {
    public static void main(String[] args) {
        int user[]={100,48,82,57,34,112,65};  // concept of sliding window and find average
        int days=3;
        int  WindowSum=0;
        int average=0;
        for(int i=0;i<days;i++){
            WindowSum=WindowSum+user[i];
        }
        average= WindowSum/days;
        System.out.println("total no of user visited "+ average);
        for(int i=1;i<=user.length-days;i++){
            WindowSum=WindowSum-user[i-1]+user[i+days-1];
            average= WindowSum/days;
            System.out.println("total no of user visited "+ average);
        }
    }
}
