public class DoubleLL {
    public class node{
        int data;
        node next;
        node prev;

        public node(int data){
            this.data=data;
            this.next = null;
            this.prev = null;
        }
    }
    public static node head;
    public static node tail;
    public static int size;

    public void addfirst(int data){
        node newnode = new node(data);
        size++;
        if(head==null){
            head=tail=newnode;
            return;
        }

        newnode.next=head;
        head.prev = newnode;
        head=newnode;
    }
    //printing the code
    public void print(){
        node temp = head;
        while(temp!=null){
            System.out.print(temp.data+"<-> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    //remove last
    public int removefirst(){
        if(head==null){
            System.out.println("the linkedlist is empty");
            return Integer.MIN_VALUE;
        }
        if(size==1){
            int val = head.data;
            head=tail=null;
             size--;
            return val;
           

        }
        int val = head.data;
        head = head.next;
        head.prev=null;
         size--;
        return val;
    }

    //reverse a doubly linkedlist
    public void reverse(){
        node curr = head;
        node prev = null;
        node next;

        while(curr!=null){
            next = curr.next;
            curr.next= prev;
            curr.prev = next;

            prev = curr;
            curr=next;
        }
        head=prev;
    }

    //
    //circular linkedlist
    public static void main(String[] args) {
        DoubleLL ll = new DoubleLL();    
        ll.addfirst(2);
        ll.addfirst(1);
        ll.addfirst(3);
        ll.print();
    }
}
