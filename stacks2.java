import java.util.Stack;
//imp questions of stack here
public class stacks2 {
    //q1 stock span
    // public static void stockSpan(int stocks[],int span[]){
    //     Stack<Integer>s = new Stack<>();
    //     span[0]=1;
    //     s.push(0);

    //     for(int i=1;i<stocks.length;i++){
    //         int currprice = stocks[i];
    //         while(!s.empty() && currprice >stocks[s.peek()]){
    //             s.pop();
    //         }
    //         if(s.isEmpty()){
    //             span[i]= i+1;
    //         }
    //         else{
    //             int prevhigh = s.peek();
    //             span[i] = i - prevhigh;
    //         }
    //         s.push(i);
    //     }
    // }
    // public static void main(String[] args) {
    //     int stocks[]={100,0,60,70,60,5,100};
    //     int span[]=new int[stocks.length];
    //     stockSpan(stocks,span);

    //     for(int i = 0;i<span.length;i++){
    //         System.out.println(span[i]+" ");
    //     }
    // }


    //q2 nextgreator element
    // public static void main(String[] args) { //O(n) optimised code given 
    //     int arr[] = {6,8,0,1,3};
    //     Stack<Integer> s = new Stack<>();
    //     int nextGreator[] = new int[arr.length];

    //     for(int i = arr.length-1;i>=0;i--){
    //         //1 while
    //         while(!s.isEmpty() && arr[s.peek()]<=arr[i]){
    //             s.pop();
    //         }
    //         //2 if else
    //         if(s.empty()){
    //             nextGreator[i] = -1;
    //         }
    //         else{
    //             nextGreator[i]=arr[s.peek()];
    //         }

    //         //3 push in s
    //         s.push(i);
    //     }
    //     for(int i = 0;i<nextGreator.length;i++){
    //         System.out.print(nextGreator[i]+ " ");
    //     }
    //     System.out.println();

    //     //variations of this given questions that can be asked 
    //     //next greator right
    //     //next greator left
    //     //next smaller right
    //     //next smaller left
    // }

    public static boolean isvalid(String str){
        Stack <Character> s = new Stack<>();
        for(int i = 0;i<str.length();i++){
        char ch = str.charAt(i);

        if(ch =='(' || ch =='{'||ch=='['){
            //opening
            s.push(ch);
        }
        else{
            if(s.isEmpty()){
                return false;
            }
            if((s.peek() =='(' && ch==')')
            || (s.peek() =='{' && ch=='}')
            || (s.peek() =='[' && ch==']')){
                s.pop();
            }else{
                return false;
            }
        }
        }
        if(s.isEmpty()){
            return true;
        }else{
            return false;
        }

    }



// duplicate parenthesis question
    public static boolean isduplicate(String str){
        int maxArea=0;
        Stack<Character>s = new Stack<>();

        for(int i = 0;i<str.length();i++){
            char ch= str.charAt(i);

            //opening operator closing
            
            //closing
            if(ch==')'){
                int count = 0;
                while(s.peek()!='('){
                    s.pop();
                    count++;
                }
                if(count<1){
                    return true;
                }else{
                    s.pop();
                }
            }else{
                //opening
                s.push(ch);
            }
        }
        return false;
    }

    //maximum area of the histogram
    public static void maxarea(int arr[]){
        int maxArea = 0;
        int nsr[]=new int[arr.length];
        int nsl[]=new int[arr.length];

        //next smaller right
        Stack<Integer> s = new Stack<>();

        for(int i =arr.length-1;i>=0;i--){
            while(!s.empty() && arr[s.peek()] >= arr[i]){
                s.pop();
            }
            if(s.isEmpty()){
                nsr[i]=arr.length;
            }else{
                //top
                nsr[i]=s.peek();
            }
            s.push(i);
        }
        //next smaller left
        s = new Stack<>();

        for(int i =0;i<arr.length;i++){
            while(!s.empty() && arr[s.peek()] >= arr[i]){
                s.pop();
            }
            if(s.isEmpty()){
                nsl[i]=arr.length;
            }else{
                //top
                nsl[i]=s.peek();
            }
            s.push(i);
        }

        //current area = width = j-i-1 = nsr[i]-nsl[i]-1
        for(int i = 0;i<arr.length;i++){
            int height = arr[i];
            int width = nsr[i]-nsl[i]-1;
            int currarea = height*width;
            maxArea = Math.max(currarea,maxArea);
        }
        System.err.println(maxArea);
    }


    public static void main(String[] args) {
        String str = "({}{}[])"; //true
        System.out.println(isvalid(str));
    }
}
