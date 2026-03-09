package Stack;
import java.util.*;
public class CopyStackinSameorder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer> st = new Stack<>();
        int n ;
        System.out.println("Enter the no of element u want to insert : ");
        n=sc.nextInt();
        System.out.println("enter the element: ");
        for(int i=1;i<=n;i++){
            int x=sc.nextInt();
            st.push(x);
        }
        System.out.println(st);
    }
}
