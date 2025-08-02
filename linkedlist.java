// import java.util.LinkedList;

// public class linkedlist {
//     public static class node{
//         int data;
//         node next;

//         public node(int data){
//             this.data = data;
//             this.next=null;
//         }
//     }  
//     public static node head;
//     public static node tail; 

//     //method to add and remove the nodes

//     public void addfirst(int data){
//         //step 1 create a new node
//         node newnode = new node(data);
//         if(head==null){
//             head = tail = newnode;
//             return;
//         }
//         //step 2 newnode = head
//         newnode.next = head;
//         //step 3 head = newnode
//         head = newnode;
    
//     }
//     //adding in last
//     //step 1 create a new node
//     // public void addlast(int data){
//     // node newnode = new node(data){
//     //     if(head==null){
//     //         head=tail=newnode;
//     //         return;
//     //     }
//     // }

// //     public void print(){
// //         if (head==null){
// //             System.out.println("LL is empty");
// //             return;
// //         }
// //         // node temp = head;
// //         // while(temp!=null){
// //         //     System.out.println(temp.data+" ");
// //         //     temp = temp.next;
// //         // }


//     public void add(int idx,int data){
//         node newnode = new node(data);
//         node temp = head;
//         int i = 0;

//         while(i<idx-1){
//             temp = temp.next;
//             i++;
//         }

//         //i = idx-1 ; temp ->prev
//         newnode.next = temp.next;
//         temp.next = newnode;
//     }

//     //removing the first and last node
//     // public int removefirst(){
//     //     int val = head.data;
//     //     head=head.next;
//     //     return val;
//     // }

//     public static int itrsearch(int key){
//         node temp = head;
//         int i = 0;
//         while(temp!= null){
//             if(temp.data==key){
//                 return i ;
//             }
//             temp = temp.next;
//             i++;
//         }
//         return -1;
//     }
//      public int helper(node head,int key){
//     //     if(head==null){
//     //         return -1;
//     //     }
//     //     if(head.data==key){
//     //         return 0;
//     //     }
//     //     int idx = helper(head.next, key){
//     //         if(idx==-1){
//     //             return -1;
//     //         }
//     //     }
//     //     return idx+1;
//      }
//     //search in recursive wat in linked list
//     public int recsearch(int key){
//         return helper(head, key);
//     }

//     public void reverse(){
//         node prev = null;
//         node curr = tail=head;
//         node next ;
//         while(curr!=null){
//             next = curr.next;
//             curr.next = prev;
//             prev=curr;
//             curr=next;
//         }
//         head = prev;

//       }

//       //find and remove the nth node
//       public void deletenthfromend(int n){
//         //calculate size
//         int sz=0;
//         node temp = head;
//         while(temp!=null){
//             sz++;
//         }

//         if(n==sz){
//             head=head.next;
//             return;
//         }
//         //size-n
//         int i = 1;
//         int itofind = sz-n;
//         node prev = head;
//         while(i<itofind){
//             prev=prev.next;
//             i++;
//         }
//         prev.next =prev.next.next;
//         return;

//       }
//       //check if a linkedlist is palindrome or not

//       //find the middle first
//       public node findmid(node head){
//         node slow = head;
//         node fast = head;

//         while(fast !=null && fast.next !=null){
//             slow = slow.next;
//             fast = fast.next.next;
//         }
//         return slow; //slow is the mid node
//       }

//       public boolean checkpalindrome(){
//         if(head==null||head.next==null){
//             return true;
//         }        //step 1 find mid

//         node midnode = findmid(head);

//         // step 2 - reverse 2nd half
//         node prev = null;
//         node curr = midnode;
//         node next;
//         while(curr!=null){
//             next = curr.next;
//             curr.next = prev;
//             prev=curr;
//             curr=next;
//         }

//         node right = prev; //right half head
//         node left = head;
//         //step 3 cehck the right and left half
//         while(right!=null){
//             if(left.data != right.data){
//                 return false;
//             }
//             left = left.next;
//             right= right.next;
//         }
//         return true;

//       }

//         public static void main(String[] args) {
//         LinkedList ll = new LinkedList<>();
//         ll.addFirst(1);
//         ll.addFirst(2);
//         ll.addLast(4);
//         ll.addLast(3);
//         System.out.println(itrsearch(4));
//     }
// }