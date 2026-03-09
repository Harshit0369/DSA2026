package LinkedList;

public class IsCycle {
    public static class node {
        int val;
      node next;

        node(int val) {
            this.val = val;
        }
    }

    public static  boolean Cycle(node head) {
        node slow = head;
        node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                return true;    //cycle exist
            }
        }
        return false;    //cycle does not exist
    }
    public static void removeCycle(node head){
        // detect cycle
        node slow=head;
        node fast=slow;
        boolean cycle =false;
        while(fast!=null && fast.next!=null) {
            slow = slow.next;
            fast = fast.next.next;
            if (fast == slow) {
                cycle = true;
                break;
            }
        }
        if(cycle==false){
            return;
            }
        //find meeting point
        slow=head;
        node prev=null;
        while(slow!=fast){
            prev=fast;
            slow=slow.next;
            fast=fast.next;
    }
        // remove cycle -> last.next= null
        prev.next=null;
    }
    public static void main(String[] args) {
        node a= new node(1);
        node b= new node(2);
        node c= new node(3);
        node d= new node(2);
       // node e= new node(3);
        a.next=b;
        b.next=c;
        c.next=d;
        d.next=b;
        System.out.println(Cycle(a));
        removeCycle(a);
        System.out.println(Cycle(a));

    }
}
