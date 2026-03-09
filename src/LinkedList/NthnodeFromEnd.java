package LinkedList;

public class NthnodeFromEnd {
//    public static node nthNode(node head,int n){
//        int size=0;
//        node temp=head;
//        while(temp!= null){
//            size++;
//            temp=temp.next;
//        }
//        int m= size-n +1;
//        // mth node from start
//        for(int i=1;i<=m-1;i++){
//            temp= temp.next;
//         }
//       return temp;
//     }
    public static node nthnode2(node head,int n){  // Q1 find nth node from end
        node fast=head;
        node slow=head;
        for(int i =1;i<=n;i++){
            fast=fast.next;
        }
        while(fast!=null){
            fast=fast.next;
            slow=slow.next;

        }
        return slow;
    }
    public static node deleteNthNode(node head,int n){   //Q2. delete the nth node from end
        node slow=head;
        node fast=head;
        for(int i=1;i<=n;i++){
            fast=fast.next;
        }
        if(fast==null){
            head=head.next;
            return head ;
        }
        while(fast.next!=null){
            slow=slow.next;
            fast=fast.next;
        }
        slow.next=slow.next.next;
   return head;
    }
    public static void display(node head){
        node temp=head;
        while(temp!=null){
            System.out.print(temp.data + " ");
            temp=temp.next;
        }
    }
    public static class node{
        int data;
        node next;
        node(int data){
            this.data=data;
        }
    }
    public static void main(String[] args) {
        node a = new node(100);
        node b = new node(13);
        node c = new node(4);
        node d = new node(5);
        node e = new node(12);
        node f = new node(10);
        a.next=b;
        b.next=c;
        c.next=d;
        d.next=e;
        e.next=f;
        node q = nthnode2(a,1);
        System.out.println(q.data);
        a=deleteNthNode(a,1);
        display(a);
    }
}
