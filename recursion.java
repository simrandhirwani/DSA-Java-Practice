public class recursion {

    public static void printDec(int n){
        if(n==1){
            System.out.println(n);
           return;
        }
        // reberse them for increasing order
        System.out.println(n+" ");
        printDec(n-1);
      
    }

    //factorial
    public static int factorial(int n){
        if(n==0){
            return 1;
        }

        int fnm1 = factorial(n-1);
        int fn = n* factorial(n-1);
        return fn;
    }

    //sum of n natural numbers
    public static int sum(int n){
        int sum;
        if(n==1){
          return 1;
        }
        int snm1 = sum(n-1);
        int sm = n + sum(n-1);
        return sm;
    }

    //finbonacci numbers
    public static int fib(int n){
        if(n==0 || n==1){
            return n;
        }

        int fnm1 = fib(n-1);
        int fnm2 = fib(n-2);
        int fn = fnm1 + fnm2 ;
        return fn;
    }


    //sorted array or not 
    public static boolean issorted(int arr[], int i){
        if(i == arr.length-1){
            return true;
        }

        if(arr[i]>arr[i+1]){
            return false;
        }

        return issorted(arr, i+1);
    }
    //first occurence of element in array
    public static int firstoccurence(int arr[],int key,int i){
        if(i == arr.length){
            return -1;
        }
        if(arr[i]==key){
            return i;
        }
       return firstoccurence(arr, key, i+1);
    }
    //last occurence of element 
    public static int lastoccurence(int arr[],int key,int i){
        if(i == arr.length){
            return -1;
        }
        int isfound = lastoccurence(arr, key, i+1);
        if(isfound == -1 && arr[i]==key){
            return i;
        }
        return isfound;
    }

    //print x to the power n - O(n)
    public static int power(int x, int  n){
        if(n==0){
            return 1;
        }
        // int xnm1 = power(x,n-1);
        // int xn = x* xnm1;
        // return xn;

        return x* power(x, n-1);
    }

    //optimised way - logn 
    public static int optimisedpower(int a,int n){
        if(n==0){
            return 1;
        }
        int halfpower =  optimisedpower(a,n/2);
        int halfpowersq = halfpower*halfpower;

        //n is odd
        if(n%2 !=0){
            halfpowersq = a*halfpowersq;
        }
        return halfpowersq;

    }

    public static void main(String[] args) {
       // int n = 10;
       // printDec(n-1);
        //factorial(5);
        int arr[] = {1,2,3,4};
        System.out.println(issorted(arr, 0));

    }
}
