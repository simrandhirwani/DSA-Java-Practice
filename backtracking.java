public class backtracking {
    public static void changeArr(int arr[],int i,int val){
        //base case
        if(i == arr.length){
            printarr(arr);
            return;
        }
        //recursion
        arr[i] = val;
        changeArr(arr, i+1, val+1);
        arr[i] = arr[i] - 2;


    }
    public static void printarr(int arr[]){
        for(int i = 0;i<arr.length;i++){
            System.out.println(arr[i]+" ");
        }
        System.out.println();
    }

    //find subsets of a given string
    public static void printsubsets(String str,String ans,int i){
       
        //base case
        if(i==str.length()){
             if(str.length()==0){
                System.out.println("null");
             }
             else{
            System.out.println(ans);
             }
            return;
        }

        //recursion
        //yes choice
        printsubsets(str, ans+str.charAt(i), i+1);
        //no choice
        printsubsets(str, ans, i+1);
    }

    public static void countPermutations(String str,String ans){
        //base case
        if(str.length()==0){
            System.out.println(ans);
            return;
        }

        //recursion - O(n * n!)
        for(int i = 0;i<str.length();i++){
            char curr = str.charAt(i);
            String newStr = str.substring(0, i)+str.substring(i+1);
            countPermutations(newStr, ans+curr);
        }

    }


    public static void main(String[] args) {
        // int arr[] = new int[5];
        // changeArr(arr, 0, 1);
        // printarr(arr);

        String str = "abc";
        countPermutations(str, " " );
        //printsubsets(str, " ", 0);

    }
}
