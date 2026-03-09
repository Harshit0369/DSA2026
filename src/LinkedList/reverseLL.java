package LinkedList;

public class reverseLL {
    public static class node{
        int val;
        node next;
        node(int val){
            this.val=val;
        }
    }
//    public static  void displayrev(node head){
//        if(head==null ) return ;          //base case
//        displayrev(head.next);            // call
//        System.out.print(head.val+ " ");  //work
//    }
//    public node reverselist(node head){
//        node curr=head;
//        node prev=null;
//        node after=null;
//        while(curr!=null){
//            after=curr.next;
//            curr.next=prev;
//            prev=curr;
//            curr=after;
//        }
//        return prev;
//    }
    public static node mid(node head) {
        node slow = head;
        node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }


    public static void main(String[] args) {
        node a = new node(3);
        node b = new node(5);
        node c = new node(1);
        node d = new node(2);
        node e = new node(4);
        node f = new node(7);
        a.next=b;
        b.next=c;
        c.next=d;
        d.next=e;
        e.next=f;
        f.next=null;
       // displayrev(a);
        System.out.println("middle "+ mid(a).val);

    }
}
