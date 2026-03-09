package LinkedList;
import java.util.*;
public class LL1 {

    public static class node {
        int data;
        node next;

        public node(int data) {
            this.data = data;
            this.next=null;
        }
    }
    public static node head;
    public static node tail;
    public static int size;

    public void addFirst(int data){
        //step1: create new node
         node newnode= new node(data);
         size++;
           if(head==null){             // special case  if only head is present
               head=tail=newnode;
               return;
           }

         //step 2: newnode k next --> head
         newnode.next=head;     // link

        //step 3: head= newnode
          head= newnode;
    }
  public void addLast(int data){
        node newNode= new node(data);
        size++;
        if(head==null){              // special case when only one element
          head=tail=newNode;
          return;
        }
        tail.next= newNode;
        tail= newNode;
  }

  public void print(){
        if(head==null){     // special case
            System.out.println("LL is empty");
         return;
        }
        node temp=head;
        while(temp!=null){
            System.out.print(temp.data+ "->");
            temp=temp.next;
        }
      System.out.println("null");
  }
   public void add(int idx, int data){
        if(idx==0){                 // special case
            addFirst(data);
            return;
        }
    node newnode= new node(data);
        size++;
    node temp= head;
    int i=0;
    while(i<idx-1){
        temp=temp.next;
        i++;
    }
    //i=idx-1 ; temp ->prev
       newnode.next=temp.next;
       temp.next=newnode;
   }

   public int  removefirst(){
        if(size==0){
            System.out.println("ll is empty");
            return Integer.MIN_VALUE;
        }
        else{
            if(size==1) {
                int val = head.data;
                head = tail = null;
                size=0;
                return val;
            }
        }
        int val=head.data;
        head=head.next;
        size--;
        return val;
    }

    public int removelast() {
        if (size == 0) {
            System.out.println("LL is empty");
            return Integer.MIN_VALUE;
        } else if (size == 1) {
            int value = head.data;
            head = tail = null;
            size = 0;
            return value;
        }
        //prev: i=size-2
        node prev=head;
        for(int i=0;i<size-2;i++){
            prev=prev.next;
        }
       int val=prev.next.data;
        prev.next=null;
        tail=prev;
        size--;
        return val;

    }
    public int Search(int key){
        node temp=head;
        int i=0;
        while(temp!=null){
            if(temp.data==key){
                return i;
            }
            temp=temp.next;
            i++;
        }
        return -1;
    }
    //methods  ---> add   --->remove

    public static void main(String[] args) {
        LL1 ll= new LL1();
        //   ll.head= new node(1);      // not in main method
        //    ll.head.next=new node(2);

        ll.addFirst(2);
        ll.addFirst(1);
        ll.addLast(4);
        ll.addLast(5);
        ll.add(2,3);
        ll.print();    // 1->2->3->4->5->null
        System.out.println(ll.size);
        ll.removefirst();
        ll.print();
        ll.removelast();
        ll.print();
        System.out.println(ll.size);
        System.out.println(ll.Search(3));
    }
}
