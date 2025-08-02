import java.util.Stack;

public class stacks1 {
    public static void pushAtBottom(Stack<Integer>s,int data){
        if(s.isEmpty()){
            s.push(data);
            return;
        }
        int top = s.pop();
        pushAtBottom(s, data);
        s.push(top);
    }

    //reverse a string using array

    public static String reversestring(String str){
        Stack<Character> s = new Stack<>();
        int idx = 0;
        while(idx <str.length()){
            s.push(str.charAt(idx));
            idx++;
        }

        StringBuilder result = new StringBuilder("");
        while(!s.isEmpty()){
            char curr = s.pop();
            result.append(curr);
        }
        return result.toString();
    }

    //reverse a stack
    // with O(n) and no extra spac taken --> implies use recursion

    public static void printstack(Stack<Integer>s){
         while(!s.isEmpty()){
            System.out.println(s.pop());
        }
    }

    public static void reversestack(Stack<Integer>s){
        if(s.isEmpty()){
            return;
        }
        int top = s.pop();
        reversestack(s);
        pushAtBottom(s, top);
    }
    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3);

        printstack(s);
        reversestack(s);
        printstack(s);
       
    }
}
