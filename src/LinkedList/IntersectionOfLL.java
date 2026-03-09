package LinkedList;

import java.util.LinkedList;

public class IntersectionOfLL {
    public class node{
        int data;
        node next;
       node(int data){
          data= this.data;
        }
    }
    public static node head;
    public void deleteFromEnd(int n ){
        int sz=0;
        node temp=head;
        while(temp!=null){
            temp=temp.next;
            sz++;
        }
        if(n==sz){
            head=head.next;   // remove first
            return;
        }
        int i=1;
        int iFind= sz-n;
        node prev=temp;
   while(i<iFind){
       prev=prev.next;
       i++;
   }
   prev.next=prev.next.next;
   return ;
    }

    public static void main(String[] args) {
        LinkedList ll= new LinkedList<>();
        ll.add(12);
        ll.add(13);
        ll.add(14);


    }
}
