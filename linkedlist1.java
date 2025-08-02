import java.util.LinkedList;

public class linkedlist1 {
    
    //reverse a linkedlist
    public class linkedlist {
    public static class node{
        int data;
        node next;

        public node(int data){
            this.data = data;
            this.next=null;
        }
    }  
    public static node head;
    public static node tail; 

    public boolean iscycle(){
        //floyds cycle algo
        node slow = head;
        node fast = head;

        while(fast!=null && fast.next !=null){
            slow = slow.next;
            fast = fast.next.next;
            if(slow==fast){
                return true; //cycle exists
            }
        }
        return false;
    }


    //removing a cycle in linkedlist
    public static void removecycle(){
        //detect the cycle
        node slow = head;
        node fast = head;
        boolean cycle = false;
        while(fast != null && fast.next != null){
            slow= slow.next;
            fast = fast.next.next;
            if(fast ==slow){
                cycle = true;
                break;
            }
        }
        if (cycle == false){
            return;
        }
        //find the meeting point
        slow = head;
        node prev = null;
        while(slow!=fast){
            prev = fast;
            slow = slow.next;
            fast = fast.next;
        }

        //remove cycle -> last.next = null
        prev.next = null; 

    }

    //helper functions
    public node getmid(node head){
        node slow = head;
        node fast = head.next;

        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast = fast.next.next;
        }
        return slow; //mid node

    }

    private node merge(node head1,node head2){
        node mergell = new node(-1);
        node temp =  mergell;

        while(head1!=null && head2 !=null ){
            if(head1.data <= head2.data){
                temp.next = head1;
                head1 = head1.next;
                temp = temp.next;
            }else{
                temp.next = head2;
                head2 = head2.next;
                temp = temp.next;
            }
        }
        while(head1!=null){
            temp.next = head1;
            head1 = head1.next;
            temp = temp.next;
        }
        while(head2!=null){
            temp.next = head2;
            head2 = head2.next;
            temp = temp.next;
        }
        return mergell.next;
    
    }


    //merge sort on a linkedlist
    public node mergesort(node head){

        if(head==null && head.next==null){
            return head;
        }
        //find mid
        node mid = getmid(head);

        //ledt and right ms
        node righthead = mid.next;
        mid.next = null;
        //merge
        node newleft = mergesort(head);
        node newright = mergesort(righthead);

        return merge(newleft,newright);
    }

    public void zigzag(){
        //find the mid
        node slow = head;
        node fast = head.next;
        while(fast==null && fast.next==null){
            slow = slow.next;
            fast = fast.next.next;
        }
        node mid = slow;

        node curr = mid.next;
        mid.next = null;
        node prev = null;
        node next;

        while(curr!=null){
            next = curr.next;
            curr.next = prev;
            prev =curr;
            curr=next;
        }
        node left = head;
        node right = prev;
        node nextl, nextr;

        //alt merge - zigzag merge
        while(left!=null && right != null){
            nextl = left.next;
            left.next = right;
            nextr = right.next;
            right.next = nextl;

            left = nextl;
            right = nextr;

        }
    }


    public static void main(String[] args) {
        // head = new node(1);
        // head.next = new node(2);
        // head.next.next.next = new node(3);
        // linkedlist in built in java collection frameworks 
        // we can only create the objects so use classes not primitive data types as int float char --> Integer Float Charachter etc
        LinkedList<Integer>ll = new LinkedList<>();

        ll.addLast(1);
        ll.addFirst(2);
        ll.addLast(3);
        ll.removeLast();
        ll.removeFirst();
    }
}
}
