package LinkedList;

public class LL1_1 {
    public static class node{
        int data;
        node next;
         node(int data){
             this.data=data;
         }
    }
    public static class linklist {
        node head = null;
        node tail = null;
        int size=0;

        void InsertAtEnd(int val) {
            node temp = new node(val);
            if (head == null) {
                head = tail = temp;
            } else {
                tail.next = temp;
                tail = temp;
            }
            size++;
        }

        void InsertAtHead(int val) {
            node temp = new node(val);
            if (head == null) {      //empty list
                head = tail = temp;
            } else {
                temp.next = head;
                head = temp;
            }
        }

        void insertAt(int idx, int val) {
            node t = new node(val);
            node temp = head;
            if (idx == size) {
                InsertAtEnd(val);
                return;
            }
            else if (idx == 0) {
                InsertAtHead(val);
                return;
            }
            else if (idx < 0 || idx > size) {
                System.out.println("wrong index");
                return;
            }
            for (int i = 0; i < idx - 1; i++) {
                temp = temp.next;
            }
            t.next = temp.next;
            temp.next = t;
            size++;
        }

        int getAt(int idx) {
            if (idx < 0 || idx > size) {
                System.out.println("wrong index");
                return -1;
            }
                node temp = head;
                for (int i = 1; i <= idx; i++) {
                    temp = temp.next;
                }
                return temp.data;
            }

            void deleteAt(int idx){
            if(idx==0){
                head=head.next;
                size--;
                return;
            }
              node temp=head;
             for(int i=1;i<=idx-1;i++){
                 temp= temp.next;
             }
             temp.next=temp.next.next;
             tail=temp;
             size--;
            }

            void display () {
                node temp = head;
                while (temp != null) {
                    System.out.print(temp.data + " ");
                    temp = temp.next;
                }
                System.out.println();
            }

//        int size() {
//            int count = 0;
//            node temp = head;
//            while (temp != null) {
//                count++;
//                temp = temp.next;
//            }
//            return count;
//       }

    }
    public static void main(String[] args) {
        linklist ll= new linklist();
        ll.InsertAtEnd(4);   //4
        ll.display();
        ll.InsertAtEnd(5);   //4->5
        ll.display();
       // System.out.println(ll.size());
        ll.InsertAtEnd(12);    //4->5->12
        ll.display();
        ll.InsertAtHead(13);    //  13->4->5->12
        ll.display();
        ll.insertAt(4,10);  // 13-> 4-> 10-> 5 ->12
        ll.display();
     ll.insertAt(0,100);    // 13 100 4 5 12 10
        ll.display();
        System.out.println(ll.getAt(3));
       // System.out.println(ll.size);
        ll.deleteAt(3);
        ll.display();
    }

}